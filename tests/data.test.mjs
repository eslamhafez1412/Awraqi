// tests/data.test.mjs — اختبارات البيانات والروابط والأمان (بدون شبكة).
import test from "node:test";
import assert from "node:assert/strict";
import { readFile } from "node:fs/promises";
import path from "node:path";

const root = path.resolve(import.meta.dirname, "..");
const data = JSON.parse(await readFile(path.join(root, "src/data/services.json"), "utf8"));

const OFFICIAL = [
  "moi.gov.eg",
  "cso.moi.gov.eg",
  "enationality.moi.gov.eg",
  "traffic.moi.gov.eg",
  "mfa.gov.eg",
  "manpower.gov.eg",
  "msmeda.org.eg",
  "khadamatmisr.gov.eg",
  "digital.gov.eg",
  "eta.gov.eg",
];

function isOfficial(url) {
  const host = new globalThis.URL(url).hostname;
  return OFFICIAL.some((d) => host === d || host.endsWith("." + d));
}

test("فيه ٣٠ خدمة على الأقل", () => {
  assert.ok(data.services.length >= 30, `عدد الخدمات ${data.services.length}`);
});

test("المعرّفات فريدة", () => {
  const ids = data.services.map((s) => s.id);
  assert.equal(new Set(ids).size, ids.length);
});

test("كل فئة معرّفة بالعربي والإنجليزي", () => {
  const cats = new Set(data.categories.map((c) => c.id));
  for (const c of data.categories) {
    assert.ok(c.nameAr && c.nameEn, `فئة بدون ترجمة: ${c.id}`);
  }
  for (const s of data.services) assert.ok(cats.has(s.category), `فئة غير معروفة: ${s.id}`);
});

test("كل خدمة لها نسخة إنجليزية غير فاضية", () => {
  for (const s of data.services) {
    assert.ok(s.nameAr && s.nameAr.length > 3, `اسم عربي ناقص: ${s.id}`);
    assert.ok(s.nameEn && s.nameEn.length > 3, `اسم إنجليزي ناقص: ${s.id}`);
    assert.ok(Array.isArray(s.documentsEn) && s.documentsEn.length > 0, `مستندات إنجليزية ناقصة: ${s.id}`);
    assert.ok(s.authorityEn && s.authorityEn.length > 5, `جهة إنجليزية ناقصة: ${s.id}`);
    assert.ok(s.fee.textEn && s.fee.textEn.length > 2, `رسوم إنجليزية ناقصة: ${s.id}`);
    assert.ok(s.duration.textEn && s.duration.textEn.length > 2, `مدة إنجليزية ناقصة: ${s.id}`);
    assert.ok(Array.isArray(s.notesEn), `ملاحظات إنجليزية ناقصة: ${s.id}`);
  }
});

test("كل خدمة لها لينك رسمي متحقق (https + نطاق رسمي + تاريخ تحقق)", () => {
  for (const s of data.services) {
    assert.ok(Array.isArray(s.links) && s.links.length > 0, `مفيش لينكات: ${s.id}`);
    for (const l of s.links) {
      assert.match(l.url, /^https:\/\//, `رابط مش https: ${s.id} → ${l.url}`);
      assert.ok(isOfficial(l.url), `نطاق غير رسمي: ${s.id} → ${l.url}`);
      assert.match(l.verifiedAt, /^\d{4}-\d{2}-\d{2}$/, `تاريخ تحقق ناقص: ${s.id}`);
      assert.ok(l.labelAr && l.labelEn, `عنوان لينك ناقص: ${s.id}`);
      assert.ok(["action", "authority", "portal", "branches", "about"].includes(l.kind), `نوع لينك غريب: ${s.id}`);
    }
    assert.ok(
      s.links.some((l) => l.kind === "action"),
      `كل خدمة لازم يبقى فيها زرار خدمة أساسي: ${s.id}`
    );
  }
});

test("خدمات الجوازات فيها لينكات مصلحة الجوازات والفروع", () => {
  const passports = data.services.filter((s) => s.category === "passport");
  assert.ok(passports.length >= 4);
  for (const s of passports) {
    const urls = s.links.map((l) => l.url);
    assert.ok(urls.some((u) => u.includes("enationality.moi.gov.eg")), `لينك مصلحة الجوازات ناقص: ${s.id}`);
    assert.ok(urls.some((u) => u.includes("/Home/Branches")), `لينك الفروع ناقص: ${s.id}`);
    assert.ok(urls.some((u) => u.includes("passports/home/getpassport")), `صفحة استخراج الجواز ناقصة: ${s.id}`);
  }
});

test("بوابة مصر الرقمية موجودة كبوابة على خدمات مدنية/مرور/شهر عقاري/قضاء", () => {
  const covered = data.services.filter((s) =>
    ["civil", "traffic", "notary", "courts"].includes(s.category)
  );
  for (const s of covered) {
    assert.ok(
      s.links.some((l) => l.url.startsWith("https://digital.gov.eg/")),
      `بوابة مصر الرقمية ناقصة: ${s.id}`
    );
  }
});

test("الرسوم: إما متحققة برقم، أو «غير مؤكد» بدون رقم مخترع (عربي وإنجليزي)", () => {
  for (const s of data.services) {
    assert.ok(["verified", "unknown"].includes(s.fee.status), `حالة رسوم غير سليمة: ${s.id}`);
    if (s.fee.status === "unknown") {
      assert.equal(s.fee.textAr, "غير مؤكد", `لازم «غير مؤكد»: ${s.id}`);
      assert.equal(s.fee.textEn, "Not verified", `English must say Not verified: ${s.id}`);
      assert.ok(!/[\d٠-٩]/.test(s.fee.textAr + s.fee.textEn), `ممنوع رقم في رسوم غير مؤكدة: ${s.id}`);
    } else {
      assert.match(s.fee.textAr, /[0-9٠-٩]/, `رسوم متحققة لازم فيها رقم: ${s.id}`);
      assert.match(s.fee.textEn, /[0-9٠-٩]/, `verified fee needs a number in English: ${s.id}`);
    }
  }
});

test("كل خدمة لها مستندات ومكان ومدة ومصدر وسطر تحديث", () => {
  for (const s of data.services) {
    assert.ok(Array.isArray(s.documentsAr) && s.documentsAr.length > 0, `مستندات ناقصة: ${s.id}`);
    assert.ok(s.authorityAr && s.authorityAr.length > 5, `مكان ناقص: ${s.id}`);
    assert.ok(s.duration.textAr && s.duration.textEn, `مدة ناقصة: ${s.id}`);
    assert.ok(s.source?.url && isOfficial(s.source.url), `مصدر غير رسمي: ${s.id}`);
    assert.ok(s.source.labelAr && s.source.labelEn, `عنوان مصدر ناقص: ${s.id}`);
    assert.match(s.updated, /^\d{4}-\d{2}-\d{2}$/, `تاريخ تحديث غير سليم: ${s.id}`);
  }
});

test("العدادات في الميتا مطابقة", () => {
  assert.equal(data.meta.servicesCount, data.services.length);
  assert.equal(
    data.meta.verifiedFees,
    data.services.filter((s) => s.fee.status === "verified").length
  );
  assert.equal(
    data.meta.servicesWithLinks,
    data.services.filter((s) => s.links.length > 0).length
  );
});

test("مفيش أي طلب لجهة خارجية في الواجهة + CSP موجود", async () => {
  const html = await readFile(path.join(root, "src/index.html"), "utf8");
  assert.ok(html.includes("Content-Security-Policy"), "CSP ناقص");
  const external = [...html.matchAll(/https?:\/\/(?!www\.w3\.org)[^\s"']+/g)].map((m) => m[0]);
  assert.deepEqual(external, [], `روابط خارجية في HTML: ${external.join(", ")}`);
});

test("ملفات الـprecache موجودة فعلًا", async () => {
  const sw = await readFile(path.join(root, "src/sw.js"), "utf8");
  const start = sw.indexOf("const ASSETS = [");
  const block = sw.slice(start, sw.indexOf("];", start));
  const listed = [...block.matchAll(/"\.\/([^"]+)"/g)].map((m) => m[1]).filter(Boolean);
  assert.ok(listed.length > 8, "قائمة precache قصيرة");
  for (const rel of listed) {
    await readFile(path.join(root, "src", rel)).catch(() => {
      assert.fail(`ملف مذكور في sw.js وغير موجود: ${rel}`);
    });
  }
});
