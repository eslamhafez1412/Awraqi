// build.mjs — ينسخ src إلى dist ويحقن معلومات الإصدار. لا سيرفر ولا شبكة.
import { cp, mkdir, rm, writeFile, readFile } from "node:fs/promises";
import { existsSync } from "node:fs";
import path from "node:path";

const root = path.resolve(import.meta.dirname, "..");
const src = path.join(root, "src");
const dist = path.join(root, "dist");

const pkg = JSON.parse(await readFile(path.join(root, "package.json"), "utf8"));
const services = JSON.parse(await readFile(path.join(src, "data", "services.json"), "utf8"));

if (!Array.isArray(services.services) || services.services.length < 30) {
  throw new Error("services.json: لازم ٣٠ خدمة على الأقل");
}

await rm(dist, { recursive: true, force: true });
await mkdir(dist, { recursive: true });
await cp(src, dist, { recursive: true });

const buildInfo = {
  name: pkg.name,
  version: pkg.version,
  builtAt: new Date().toISOString(),
  servicesCount: services.services.length,
};
await writeFile(path.join(dist, "build.json"), JSON.stringify(buildInfo, null, 2), "utf8");

// بصمة إصدار لملف الـservice worker حتى يتبدل الكاش مع كل نشر
const swPath = path.join(dist, "sw.js");
const sw = await readFile(swPath, "utf8");
await writeFile(swPath, sw.replace("__BUILD__", buildInfo.builtAt), "utf8");

console.log(`built ${pkg.name} v${pkg.version} · ${buildInfo.servicesCount} خدمة · ${buildInfo.builtAt}`);
if (!existsSync(path.join(dist, "index.html"))) throw new Error("dist/index.html ناقص");
