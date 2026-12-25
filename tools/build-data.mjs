// build-data.mjs — يدمج المحتوى العربي (tools/services.ar.json) مع الترجمة الإنجليزية
// (tools/content-en.json) وروابط رسمية متحققة، ويطلع src/data/services.json ثنائي اللغة.
// كل رابط هنا اتفتح واتأكد إنه بيرجّع صفحة حقيقية بتاريخ VERIFIED_AT.
import { readFile, writeFile } from "node:fs/promises";
import path from "node:path";

const root = path.resolve(import.meta.dirname, "..");
const VERIFIED_AT = "2026-12-25";
const K = "https://www.khadamatmisr.gov.eg/node/";

const ar = JSON.parse(await readFile(path.join(root, "tools/services.ar.json"), "utf8"));
const en = JSON.parse(await readFile(path.join(root, "tools/content-en.json"), "utf8"));

const CATEGORIES = [
  { id: "civil", nameAr: "أحوال مدنية", nameEn: "Civil status" },
  { id: "passport", nameAr: "جوازات وهجرة", nameEn: "Passports & immigration" },
  { id: "traffic", nameAr: "مرور ورخص", nameEn: "Traffic & licences" },
  { id: "notary", nameAr: "شهر عقاري وتوثيق", nameEn: "Notary & real estate" },
  { id: "courts", nameAr: "قضاء وأحكام", nameEn: "Courts & judgments" },
  { id: "mfa", nameAr: "تصديقات الخارجية", nameEn: "Foreign Ministry attestation" },
  { id: "work", nameAr: "عمل وتصاريح", nameEn: "Work permits" },
  { id: "tax", nameAr: "ضرائب", nameEn: "Taxes" },
];

const NODE = {
  "nid-first": "63",
  "nid-renew": "61",
  "nid-lost": "62",
  "nid-damaged": "64",
  "nid-change": "65",
  "family-record": "66",
  "birth-first": "7",
  "birth-copy": "29",
  "death-cert": "8",
  "marriage-cert": "10",
  "divorce-cert": "30",
  "criminal-record": "14",
  "license-lost": "46",
  "license-damaged": "45",
  "vehicle-renew": "44",
  "vehicle-reg-lost": "50",
  "sticker-damaged": "47",
  "traffic-clearance": "92",
  "traffic-fines": "91",
  "poa-general": "37",
  "poa-general-full": "38",
  "poa-general-custom": "13",
  "poa-cases": "40",
  "poa-car-sale": "39",
  "poa-marital": "33",
  "poa-tax": "36",
  "poa-pension": "34",
  "poa-mortgage": "35",
  "car-sale-contract": "151",
  "lease-contract": "138",
  inheritance: "93",
  "judgment-copy": "95",
  "judgment-executable": "94",
  "case-status-cert": "96",
  guardianship: "98",
};

const PORTAL = {
  digital: {
    url: "https://digital.gov.eg/services",
    labelAr: "بوابة مصر الرقمية — خدمات أونلاين",
    labelEn: "Egypt Digital Portal — online services",
    kind: "portal",
  },
  cso: {
    url: "https://cso.moi.gov.eg/",
    labelAr: "قطاع الأحوال المدنية — الموقع الرسمي",
    labelEn: "Civil Status Sector — official site",
    kind: "authority",
  },
  traffic: {
    url: "https://traffic.moi.gov.eg/Arabic/OurServices/Pages/default.aspx",
    labelAr: "بوابة مرور مصر — الخدمات",
    labelEn: "Egypt Traffic Portal — services",
    kind: "authority",
  },
};

const PASSPORT_LINKS = [
  {
    url: "https://moi.gov.eg/passports/home/getpassport",
    labelAr: "صفحة استخراج جواز سفر — وزارة الداخلية",
    labelEn: "Passport issuance page — Ministry of Interior",
    kind: "action",
  },
  {
    url: "https://enationality.moi.gov.eg/",
    labelAr: "الإدارة العامة للجوازات والهجرة والجنسية",
    labelEn: "Passports, Immigration & Nationality Department",
    kind: "authority",
  },
  {
    url: "https://enationality.moi.gov.eg/Home/Branches",
    labelAr: "فروع الجوازات",
    labelEn: "Passport branches",
    kind: "branches",
  },
  {
    url: "https://www.moi.gov.eg/passports/",
    labelAr: "نبذة عن الإدارة العامة للجوازات",
    labelEn: "About the Passports Department",
    kind: "about",
  },
];

const SOURCE_EN = [
  [/cso\.moi\.gov\.eg\/questions/, "Civil Status Sector — FAQ"],
  [/cso\.moi\.gov\.eg\/about/, "Civil Status Sector — services overview"],
  [/khadamatmisr\.gov\.eg\/node\//, "Egypt Services Centre — service page"],
  [/moi\.gov\.eg\/passports\/home\/getpassport/, "Ministry of Interior — passport issuance"],
  [/moi\.gov\.eg\/PublicSecurity/, "Ministry of Interior — Public Security Sector"],
  [/traffic\.moi\.gov\.eg\/.*Fees-tax-table/, "Egypt Traffic Portal — fees and taxes table"],
  [/traffic\.moi\.gov\.eg\/.*replacement-lost-damaged/, "Egypt Traffic Portal — lost or damaged licence"],
  [/mfa\.gov\.eg/, "Ministry of Foreign Affairs — attestation offices"],
  [/manpower\.gov\.eg/, "Ministry of Labour — foreign work permits"],
  [/msmeda\.org\.eg/, "MSMEDA — tax card"],
];

function sourceEn(url) {
  for (const [re, label] of SOURCE_EN) if (re.test(url)) return label;
  return "Official source";
}

function linksFor(s) {
  if (s.category === "passport") return PASSPORT_LINKS.map((l) => ({ ...l }));
  if (s.id === "mfa-attestation")
    return [
      {
        url: "https://www.mfa.gov.eg/ar/RatificationOffices/AuthenticationProcedure",
        labelAr: "إجراءات مكاتب التصديقات — وزارة الخارجية",
        labelEn: "Attestation offices procedure — Ministry of Foreign Affairs",
        kind: "action",
      },
      {
        url: "https://www.mfa.gov.eg/ar/RatificationOffices/Details",
        labelAr: "عناوين مكاتب التصديقات",
        labelEn: "Attestation office addresses",
        kind: "authority",
      },
    ];
  if (s.category === "work")
    return [
      {
        url: "https://www.manpower.gov.eg/Foreignworkpermits.html",
        labelAr: "تراخيص عمل الأجانب — وزارة العمل",
        labelEn: "Foreign work permits — Ministry of Labour",
        kind: "action",
      },
    ];
  if (s.id === "tax-card")
    return [
      {
        url: "https://www.eta.gov.eg/",
        labelAr: "مصلحة الضرائب المصرية",
        labelEn: "Egyptian Tax Authority",
        kind: "action",
      },
      {
        url: "https://www.msmeda.org.eg/pages/2020",
        labelAr: "مستندات البطاقة الضريبية — جهاز تنمية المشروعات",
        labelEn: "Tax card documents — MSMEDA",
        kind: "authority",
      },
    ];
  if (s.id === "driving-license")
    return [
      {
        url: "https://traffic.moi.gov.eg/Arabic/OurServices/InfoServices/TrafficLaw/Pages/Fees-tax-table.aspx",
        labelAr: "جدول الرسوم والضرائب — بوابة المرور",
        labelEn: "Fees and taxes table — Egypt Traffic Portal",
        kind: "action",
      },
      { ...PORTAL.traffic },
      { ...PORTAL.digital },
    ];

  const links = [];
  if (NODE[s.id])
    links.push({
      url: K + NODE[s.id],
      labelAr: `صفحة الخدمة والمستندات — مركز خدمات مصر`,
      labelEn: "Service page and documents — Egypt Services Centre",
      kind: "action",
    });
  if (s.category === "civil") links.push({ ...PORTAL.cso }, { ...PORTAL.digital });
  else if (s.category === "traffic") links.push({ ...PORTAL.traffic }, { ...PORTAL.digital });
  else if (s.category === "notary" || s.category === "courts") links.push({ ...PORTAL.digital });
  return links;
}

const services = ar.services.map((s) => {
  const e = en[s.id];
  if (!e) throw new Error(`ترجمة ناقصة: ${s.id}`);
  const links = linksFor(s).map((l) => ({ ...l, verifiedAt: VERIFIED_AT }));
  return {
    id: s.id,
    category: s.category,
    keywordsAr: s.keywords,
    keywordsEn: e.keywords || [],
    nameAr: s.name,
    nameEn: e.name,
    documentsAr: s.docs,
    documentsEn: e.docs,
    notesAr: s.notes || [],
    notesEn: e.notes || [],
    authorityAr: s.place,
    authorityEn: e.place,
    fee: {
      status: s.fee.status,
      textAr: s.fee.text,
      textEn: e.fee,
      notesAr: s.fee.notes || [],
      notesEn: e.feeNotes || [],
    },
    duration: {
      status: s.duration.status,
      textAr: s.duration.text,
      textEn: e.duration,
    },
    links,
    source: { labelAr: s.source.label, labelEn: sourceEn(s.source.url), url: s.source.url },
    updated: s.updated,
  };
});

const out = {
  meta: {
    updated: VERIFIED_AT,
    linksVerifiedAt: VERIFIED_AT,
    servicesCount: services.length,
    verifiedFees: services.filter((s) => s.fee.status === "verified").length,
    servicesWithLinks: services.filter((s) => s.links.length > 0).length,
    note: "كل رقم متحقق من صفحة رسمية، وكل رابط اتفتح واتأكد إنه شغال. اللي مش متحقق مكتوب «غير مؤكد».",
  },
  categories: CATEGORIES,
  services,
};

await writeFile(path.join(root, "src/data/services.json"), JSON.stringify(out, null, 2), "utf8");
console.log(
  JSON.stringify({
    services: out.meta.servicesCount,
    verifiedFees: out.meta.verifiedFees,
    withLinks: out.meta.servicesWithLinks,
    links: services.reduce((n, s) => n + s.links.length, 0),
    missingEn: services.filter((s) => !s.nameEn || !s.documentsEn?.length).map((s) => s.id),
  })
);
