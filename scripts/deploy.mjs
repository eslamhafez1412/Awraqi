// deploy.mjs — نشر dist على Cloudflare Pages (Direct Upload) عبر API.
// التوكن بيُقرأ من ملف في الـsandbox (لا يُطبع ولا يُسجل).
import { readFile, readdir, stat } from "node:fs/promises";
import path from "node:path";

const root = path.resolve(import.meta.dirname, "..");
const dist = path.join(root, "dist");

const TOKEN_FILE = process.env.CF_TOKEN_FILE;
const ACCOUNT = process.env.CF_ACCOUNT;
const PROJECT = process.env.CF_PROJECT || "awraqi";
const BRANCH = process.env.CF_BRANCH || "main";

if (!TOKEN_FILE || !ACCOUNT) {
  console.error("لازم CF_TOKEN_FILE و CF_ACCOUNT");
  process.exit(1);
}
const token = (await readFile(TOKEN_FILE, "utf8")).trim();

async function walk(dir, base = "") {
  const out = [];
  for (const entry of await readdir(dir, { withFileTypes: true })) {
    const rel = path.join(base, entry.name);
    const full = path.join(dir, entry.name);
    if (entry.isDirectory()) out.push(...(await walk(full, rel)));
    else out.push({ rel, full });
  }
  return out;
}

const files = await walk(dist);
const form = new FormData();
const manifest = {};
const { createHash } = await import("node:crypto");
for (const f of files) {
  const buf = await readFile(f.full);
  const rel = "/" + f.rel.split(path.sep).join("/");
  const hash = createHash("sha256").update(buf).digest("hex").slice(0, 32);
  manifest[rel] = hash;
  form.append(hash, new Blob([buf]), path.basename(f.rel));
}
form.append("manifest", JSON.stringify(manifest));
form.append("branch", BRANCH);

const url = `https://api.cloudflare.com/client/v4/accounts/${ACCOUNT}/pages/projects/${PROJECT}/deployments`;
const res = await fetch(url, { method: "POST", headers: { Authorization: `Bearer ${token}` }, body: form });
const json = await res.json();

if (!json.success) {
  console.error("فشل النشر:", JSON.stringify(json.errors));
  process.exit(1);
}
console.log(
  JSON.stringify(
    {
      project: PROJECT,
      deployment: json.result.id,
      url: json.result.url,
      stage: json.result.latest_stage?.name,
      files: files.length,
    },
    null,
    2
  )
);
