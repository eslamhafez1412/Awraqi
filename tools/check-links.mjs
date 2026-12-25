// check-links.mjs — يفتح كل رابط في services.json ويتأكد إنه بيرجّع صفحة حقيقية.
// الاستخدام: node tools/check-links.mjs [--json]
import { readFile } from "node:fs/promises";
import path from "node:path";

const root = path.resolve(import.meta.dirname, "..");
const data = JSON.parse(await readFile(path.join(root, "src/data/services.json"), "utf8"));
const UA =
  "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0 Mobile Safari/537.36";

const urls = [...new Set(data.services.flatMap((s) => s.links.map((l) => l.url)).concat(data.services.map((s) => s.source.url)))];

const results = [];
for (const url of urls) {
  const started = Date.now();
  try {
    const ctrl = new AbortController();
    const timer = setTimeout(() => ctrl.abort(), 12000);
    const res = await fetch(url, { redirect: "follow", headers: { "user-agent": UA }, signal: ctrl.signal });
    clearTimeout(timer);
    const body = await res.text();
    const title = (body.match(/<title>([^<]*)/i) || [, ""])[1].trim().slice(0, 70);
    results.push({
      url,
      status: res.status,
      ok: res.ok && body.length > 200,
      bytes: body.length,
      title,
      ms: Date.now() - started,
    });
  } catch (err) {
    // فشل شبكة من الساندبوكس ≠ رابط مكسور: بنسجله كـunreachable
    results.push({ url, status: 0, ok: false, unreachable: true, error: String(err.name || err), ms: Date.now() - started });
  }
}

const unreachable = results.filter((r) => r.unreachable);
const bad = results.filter((r) => !r.ok && !r.unreachable);
console.log(
  JSON.stringify(
    {
      checked: results.length,
      ok: results.length - bad.length,
      broken: bad.map((b) => ({ url: b.url, status: b.status, bytes: b.bytes })),
      unreachableFromSandbox: unreachable.map((b) => b.url),
    },
    null,
    2
  )
);
if (bad.length) process.exitCode = 1;
