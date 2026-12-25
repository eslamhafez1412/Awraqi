import puppeteer from "puppeteer-core";

const SITE = process.env.URL || "https://awraqi-35n.pages.dev/";
const OUT = "/downloads";
const browser = await puppeteer.launch({
  executablePath: "/usr/bin/google-chrome",
  headless: "new",
  args: ["--no-sandbox", "--disable-dev-shm-usage"],
});
const page = await browser.newPage();
await page.emulate({
  viewport: { width: 400, height: 860, deviceScaleFactor: 2, isMobile: true, hasTouch: true },
  userAgent:
    "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0 Mobile Safari/537.36",
});
const errors = [];
page.on("console", (m) => m.type() === "error" && errors.push(m.text()));
page.on("pageerror", (e) => errors.push("pageerror: " + e.message));
const wait = (ms) => new Promise((r) => setTimeout(r, ms));

await page.goto(SITE, { waitUntil: "networkidle2" });
await wait(1500);

// أضف ورقتين (عربي)
for (const [type, label, issued, expiry] of [
  ["nid", "بطاقتي", "2023-03-10", "2027-05-20"],
  ["passport", "جواز السفر", "2024-08-01", "2027-02-10"],
]) {
  await page.click("#btn-add");
  await page.waitForSelector("#dialog-paper[open]");
  await page.select("#f-type", type);
  await page.type("#f-label", label);
  await page.evaluate((v) => (document.querySelector("#f-issued").value = v), issued);
  await page.evaluate((v) => (document.querySelector("#f-expiry").value = v), expiry);
  await page.click("#form-paper button[type=submit]");
  await wait(600);
}
await wait(2500);
await page.screenshot({ path: `${OUT}/aw2-1-papers-ar.png` });

await page.goto(SITE + "#/services", { waitUntil: "networkidle2" });
await wait(900);
await page.screenshot({ path: `${OUT}/aw2-2-services-ar.png` });

await page.goto(SITE + "#/service/passport-new", { waitUntil: "networkidle2" });
await wait(900);
await page.screenshot({ path: `${OUT}/aw2-3-detail-ar.png` });
await page.evaluate(() => window.scrollTo(0, 1500));
await wait(400);
await page.screenshot({ path: `${OUT}/aw2-4-branches-ar.png` });

// إنجليزي
await page.goto(SITE, { waitUntil: "networkidle2" });
await wait(600);
await page.click("#btn-lang");
await wait(800);
await page.screenshot({ path: `${OUT}/aw2-5-papers-en.png` });
await page.goto(SITE + "#/services", { waitUntil: "networkidle2" });
await wait(800);
await page.screenshot({ path: `${OUT}/aw2-6-services-en.png` });
await page.goto(SITE + "#/service/passport-new", { waitUntil: "networkidle2" });
await wait(800);
await page.screenshot({ path: `${OUT}/aw2-7-detail-en.png` });

const dir = await page.evaluate(() => ({
  lang: document.documentElement.lang,
  dir: document.documentElement.dir,
  stored: localStorage.getItem("awraqi.lang"),
  services: document.querySelectorAll("#services-list .item").length,
}));
console.log(JSON.stringify({ errors, dir }, null, 2));
await browser.close();
