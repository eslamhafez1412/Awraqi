#!/usr/bin/env node
/**
 * مصدر الحقيقة الواحد لبيانات الخدمات — Single source of truth.
 *
 * المصدر:  awraqi/src/data/services.json   (ناتج tools/build-data.mjs من services.ar.json + content-en.json)
 * التابع:  awraqi/android/app/src/main/assets/services.json
 *
 * الاستخدام:  node tools/sync-android.mjs          (نسخ)
 *             node tools/sync-android.mjs --check  (فحص بس، كود خروج 1 لو مختلفين)
 */
import { readFileSync, writeFileSync, existsSync } from "node:fs";
import { createHash } from "node:crypto";
import { dirname, resolve } from "node:path";
import { fileURLToPath } from "node:url";

const here = dirname(fileURLToPath(import.meta.url));
const SRC = resolve(here, "../src/data/services.json");
const DST = resolve(here, "../android/app/src/main/assets/services.json");
const sha = (buf) => createHash("sha256").update(buf).digest("hex");

if (!existsSync(SRC)) {
  console.error("✗ المصدر مش موجود: " + SRC + " — شغّل node tools/build-data.mjs الأول");
  process.exit(2);
}
const src = readFileSync(SRC);
const check = process.argv.includes("--check");
const dst = existsSync(DST) ? readFileSync(DST) : null;

if (dst && sha(src) === sha(dst)) {
  console.log("✓ النسختين متطابقتين (" + sha(src).slice(0, 12) + "…)");
  process.exit(0);
}
if (check) {
  console.error("✗ نسخة الأندرويد مختلفة عن المصدر — شغّل node tools/sync-android.mjs");
  process.exit(1);
}
writeFileSync(DST, src);
console.log("✓ اتنسخت " + (src.length / 1024).toFixed(0) + " ك.ب من المصدر لنسخة الأندرويد (" + sha(src).slice(0, 12) + "…)");
