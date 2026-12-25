// offline-check.mjs — يتأكد إن التطبيق بيفتح أوفلاين بعد أول زيارة، وإن الـSW اتسجل.
import puppeteer from "puppeteer-core";

const URL = process.env.URL || "https://awraqi-35n.pages.dev/";
const browser = await puppeteer.launch({
  executablePath: "/usr/bin/google-chrome",
  headless: "new",
  args: ["--no-sandbox", "--disable-dev-shm-usage"],
});
const page = await browser.newPage();
await page.setViewport({ width: 400, height: 860, isMobile: true, hasTouch: true });
await page.goto(URL, { waitUntil: "networkidle2" });
await new Promise((r) => setTimeout(r, 2500));

const swState = await page.evaluate(async () => {
  const reg = await navigator.serviceWorker.getRegistration();
  return { registered: Boolean(reg), active: Boolean(reg?.active), scope: reg?.scope };
});

const before = await page.evaluate(() => document.querySelectorAll("#services-list .item").length);

await page.setOfflineMode(true);
await page.reload({ waitUntil: "domcontentloaded" });
await new Promise((r) => setTimeout(r, 1500));
const offline = await page.evaluate(() => ({
  title: document.title,
  brand: document.querySelector("h1")?.textContent,
  items: document.querySelectorAll("#services-list .item").length,
  online: navigator.onLine,
}));

console.log(JSON.stringify({ swState, itemsOnline: before, offline }, null, 2));
await browser.close();
