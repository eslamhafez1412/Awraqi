import puppeteer from "puppeteer-core";

const URL = process.env.URL || "https://awraqi-35n.pages.dev/";
const OUT = "/downloads";
const browser = await puppeteer.launch({
  executablePath: "/usr/bin/google-chrome",
  headless: "new",
  args: ["--no-sandbox", "--disable-dev-shm-usage", "--lang=ar-EG"],
});
const page = await browser.newPage();
await page.emulate({
  viewport: { width: 400, height: 860, deviceScaleFactor: 2, isMobile: true, hasTouch: true },
  userAgent:
    "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0 Mobile Safari/537.36",
});
const errors = [];
page.on("console", (m) => {
  if (m.type() === "error") errors.push(m.text());
});
page.on("pageerror", (e) => errors.push("pageerror: " + e.message));

await page.goto(URL, { waitUntil: "networkidle2" });
await new Promise((r) => setTimeout(r, 900));
await page.screenshot({ path: `${OUT}/awraqi-1-papers-empty.png` });

for (const [type, label, issued, expiry] of [
  ["بطاقة رقم قومي", "بطاقتي", "2023-03-10", "2027-05-20"],
  ["جواز سفر", "جواز السفر", "2024-08-01", "2027-02-10"],
]) {
  await page.click("#btn-add");
  await page.waitForSelector("#dialog-paper[open]");
  await page.select("#f-type", type);
  await page.type("#f-label", label);
  await page.evaluate((v) => {
    document.querySelector("#f-issued").value = v;
  }, issued);
  await page.evaluate((v) => {
    document.querySelector("#f-expiry").value = v;
  }, expiry);
  await page.click("#form-paper button[type=submit]");
  await new Promise((r) => setTimeout(r, 500));
}
await new Promise((r) => setTimeout(r, 3000));
await page.screenshot({ path: `${OUT}/awraqi-2-papers.png` });

await page.goto(URL + "#/services", { waitUntil: "networkidle2" });
await new Promise((r) => setTimeout(r, 700));
await page.screenshot({ path: `${OUT}/awraqi-3-services.png` });

await page.goto(URL + "#/service/passport-new", { waitUntil: "networkidle2" });
await new Promise((r) => setTimeout(r, 3200));
await page.screenshot({ path: `${OUT}/awraqi-4-detail.png` });
await page.evaluate(() => window.scrollBy(0, 620));
await new Promise((r) => setTimeout(r, 500));
await page.screenshot({ path: `${OUT}/awraqi-4b-detail-fees.png` });

await page.goto(URL + "privacy", { waitUntil: "networkidle2" });
await new Promise((r) => setTimeout(r, 500));
await page.screenshot({ path: `${OUT}/awraqi-5-privacy.png` });

const counts = await page.evaluate(() => null);
console.log(JSON.stringify({ errors, lastUrl: page.url(), counts }, null, 2));
await browser.close();
