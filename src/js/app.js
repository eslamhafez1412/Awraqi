// app.js — واجهة أوراقي. مفيش أي طلب شبكة خارج الموقع نفسه. عربي/إنجليزي.
import {
  loadPapers,
  savePapers,
  statusOf,
  ensureNotificationPermission,
  checkExpiryAlerts,
} from "./store.js";
import { t, typeLabel, PAPER_TYPES } from "./i18n.js";

const LANG_KEY = "awraqi.lang";
const state = {
  data: null,
  papers: [],
  view: "papers",
  category: "all",
  query: "",
  lang: localStorage.getItem(LANG_KEY) === "en" ? "en" : "ar",
  detailId: null,
};

const $ = (sel) => document.querySelector(sel);
const L = (k, vars) => t(state.lang, k, vars);
const pick = (obj, base) => obj[`${base}${state.lang === "ar" ? "Ar" : "En"}`] ?? obj[`${base}Ar`] ?? "";

/* ---------- أيقونات ---------- */
const SVG = {
  docs: '<svg viewBox="0 0 24 24" width="18" height="18" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><path d="M14 3H7a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V8z"/><path d="M14 3v5h5"/></svg>',
  money: '<svg viewBox="0 0 24 24" width="18" height="18" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><rect x="2.5" y="6" width="19" height="12" rx="2.5"/><circle cx="12" cy="12" r="2.6"/><path d="M6 10v4M18 10v4"/></svg>',
  clock: '<svg viewBox="0 0 24 24" width="18" height="18" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="9"/><path d="M12 7.5V12l3 2"/></svg>',
  pin: '<svg viewBox="0 0 24 24" width="18" height="18" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><path d="M12 21s7-6.1 7-11a7 7 0 1 0-14 0c0 4.9 7 11 7 11z"/><circle cx="12" cy="10" r="2.6"/></svg>',
  bulb: '<svg viewBox="0 0 24 24" width="18" height="18" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><path d="M9 18h6"/><path d="M10 21h4"/><path d="M12 3a6 6 0 0 0-3.5 10.9V16h7v-2.1A6 6 0 0 0 12 3z"/></svg>',
  link: '<svg viewBox="0 0 24 24" width="18" height="18" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><path d="M10 13a5 5 0 0 0 7 0l2-2a5 5 0 0 0-7-7l-1 1"/><path d="M14 11a5 5 0 0 0-7 0l-2 2a5 5 0 0 0 7 7l1-1"/></svg>',
  ext: '<svg viewBox="0 0 24 24" width="16" height="16" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M14 4h6v6"/><path d="M20 4 11 13"/><path d="M19 14v5a1 1 0 0 1-1 1H5a1 1 0 0 1-1-1V6a1 1 0 0 1 1-1h5"/></svg>',
};

/* ---------- أدوات ---------- */
function el(tag, props = {}, children = []) {
  const node = document.createElement(tag);
  for (const [k, v] of Object.entries(props)) {
    if (v === undefined || v === null || v === false) continue;
    if (k === "class") node.className = v;
    else if (k === "text") node.textContent = v;
    else if (k === "html") node.innerHTML = v;
    else if (k.startsWith("on") && typeof v === "function") node.addEventListener(k.slice(2), v);
    else node.setAttribute(k, v);
  }
  for (const c of [].concat(children)) if (c) node.append(c);
  return node;
}

function icon(name) {
  return el("span", { class: "ico", "aria-hidden": "true", html: SVG[name] || "" });
}

function normalize(s) {
  return (s || "")
    .toString()
    .toLowerCase()
    .replace(/[\u064B-\u0652\u0670\u0640]/g, "")
    .replace(/[أإآٱ]/g, "ا")
    .replace(/ى/g, "ي")
    .replace(/ة/g, "ه")
    .replace(/[ؤئ]/g, "ء")
    .replace(/\s+/g, " ")
    .trim();
}

function toast(msg) {
  const box = $("#toast");
  box.textContent = msg;
  box.hidden = false;
  clearTimeout(toast._t);
  toast._t = setTimeout(() => (box.hidden = true), 2800);
}

function fmtDate(iso) {
  if (!iso) return "";
  const locale = state.lang === "ar" ? "ar-EG-u-nu-latn" : "en-GB";
  return new Date(iso + "T00:00:00").toLocaleDateString(locale, {
    year: "numeric",
    month: "long",
    day: "numeric",
  });
}

function externalLink(link, cls = "link-row") {
  return el(
    "a",
    { class: cls, href: link.url, target: "_blank", rel: "noopener noreferrer" },
    [el("span", { text: pick(link, "label") }), el("span", { class: "ext", "aria-hidden": "true", html: SVG.ext })]
  );
}

function renderBuildInfo() {
  const bi = window.__build;
  const count = state.data?.meta.servicesCount ?? 0;
  $("#build-info").textContent = bi
    ? `${L("version", { v: bi.version })} · ${L("servicesCountLabel", { n: count })}`
    : L("servicesCountLabel", { n: count });
}

/* ---------- اللغة ---------- */
function applyStaticText() {
  const lang = state.lang;
  document.documentElement.lang = lang;
  document.documentElement.dir = lang === "ar" ? "rtl" : "ltr";
  $("#brand-name").textContent = L("appName");
  $("#brand-tagline").textContent = L("tagline");
  $("#papers-title").textContent = L("papersTitle");
  $("#papers-hint").textContent = L("papersHint");
  $("#btn-add").textContent = L("addPaper");
  $("#empty-title").textContent = L("emptyTitle");
  $("#empty-body").textContent = L("emptyBody");
  $("#services-title").textContent = L("servicesTitle");
  $("#search").placeholder = L("searchPlaceholder");
  $("#no-results").textContent = L("noResults");
  $("#btn-back").textContent = L("back");
  $("#tab-papers-label").textContent = L("navPapers");
  $("#tab-services-label").textContent = L("navServices");
  $("#privacy-link").textContent = L("privacy");
  $("#btn-lang").textContent = L("langButton");
  $("#btn-alerts").setAttribute("aria-label", L("alerts"));
  $("#dialog-title").textContent = L("addTitle");
  $("#lbl-type").textContent = L("fType");
  $("#lbl-label").textContent = L("fLabel");
  $("#lbl-issued").textContent = L("fIssued");
  $("#lbl-expiry").textContent = L("fExpiry");
  $("#btn-save").textContent = L("save");
  $("#btn-cancel").textContent = L("cancel");
  $("#dialog-hint").textContent = L("dialogHint");
  renderTypeOptions();
}

function renderTypeOptions() {
  const sel = $("#f-type");
  const prev = sel.value;
  sel.replaceChildren(
    el("option", { value: "", text: L("choose") }),
    ...PAPER_TYPES.map((p) => el("option", { value: p.id, text: p[state.lang] }))
  );
  if (prev) sel.value = prev;
}

function setLang(lang) {
  state.lang = lang;
  localStorage.setItem(LANG_KEY, lang);
  applyStaticText();
  renderPortalBanner();
  renderChips();
  renderServices();
  renderPapers();
  if (state.view === "detail" && state.detailId) {
    const s = state.data?.services.find((x) => x.id === state.detailId);
    if (s) renderDetail(s);
  }
  renderBuildInfo();
}

/* ---------- أوراقي ---------- */
function barEl(warn, pct) {
  const bar = el("div", { class: `bar${warn ? " warn" : ""}`, "aria-hidden": "true" });
  const fill = el("span");
  fill.style.width = `${pct}%`;
  bar.append(fill);
  return bar;
}

function statusLabel(st) {
  if (st.days < 0) return L("expired", { n: Math.abs(st.days) });
  if (st.days === 0) return L("expiresToday");
  return L("daysLeft", { n: st.days });
}

function renderPapers() {
  const list = $("#papers-list");
  list.replaceChildren();
  $("#papers-empty").hidden = state.papers.length > 0;

  const sorted = [...state.papers].sort((a, b) => a.expiry.localeCompare(b.expiry));
  for (const p of sorted) {
    const st = statusOf(p);
    const total = p.issued
      ? Math.max(1, Math.round((new Date(p.expiry) - new Date(p.issued)) / 86400000))
      : 365;
    const pct = Math.min(100, Math.round((Math.max(0, st.days) / total) * 100));
    const warn = st.level !== "ok";
    const typeName = typeLabel(p.type, state.lang);

    list.append(
      el("article", { class: "card" }, [
        el("div", { class: "card-head" }, [
          el("div", {}, [
            el("div", { class: "card-title", text: p.label || typeName }),
            el("div", { class: "card-sub", text: `${typeName} · ${fmtDate(p.expiry)}` }),
          ]),
          el("div", { class: `days${warn ? " warn" : ""}`, text: statusLabel(st) }),
        ]),
        barEl(warn, pct),
        el("div", { class: "card-actions" }, [
          el("button", {
            class: "mini",
            type: "button",
            text: L("serviceLinkBtn"),
            onclick: () => {
              const type = PAPER_TYPES.find((x) => x.id === p.type) || PAPER_TYPES.find((x) => x.ar === p.type);
              if (type?.serviceId) goService(type.serviceId);
              else toast(L("toastNoService"));
            },
          }),
          el("button", {
            class: "mini danger",
            type: "button",
            text: L("deleteBtn"),
            onclick: () => deletePaper(p.id),
          }),
        ]),
      ])
    );
  }
}

async function addPaper(form) {
  const type = $("#f-type").value;
  const label = $("#f-label").value.trim();
  const issued = $("#f-issued").value || "";
  const expiry = $("#f-expiry").value;
  if (!type || !expiry) return;
  state.papers.push({
    id: "p_" + Date.now().toString(36) + Math.random().toString(36).slice(2, 6),
    type,
    label: label || typeLabel(type, state.lang),
    issued,
    expiry,
    createdAt: new Date().toISOString(),
  });
  await savePapers(state.papers);
  form.reset();
  renderPapers();
  toast(L("toastSaved"));
  checkExpiryAlerts(state.papers).catch(() => {});
}

async function deletePaper(id) {
  state.papers = state.papers.filter((p) => p.id !== id);
  await savePapers(state.papers);
  renderPapers();
  toast(L("toastDeleted"));
}

/* ---------- الخدمات ---------- */
function serviceMatches(s, q) {
  if (!q) return true;
  const hay = normalize(
    [
      s.nameAr,
      s.nameEn,
      ...(s.keywordsAr || []),
      ...(s.keywordsEn || []),
      ...(s.documentsAr || []),
      ...(s.documentsEn || []),
    ].join(" ")
  );
  return q.split(" ").every((w) => hay.includes(w));
}

function renderPortalBanner() {
  const box = $("#portal-banner");
  if (!box) return;
  box.replaceChildren(
    el("div", { class: "pb-text" }, [
      el("strong", { text: L("portalTitle") }),
      el("p", { class: "muted", text: L("portalBody") }),
    ]),
    el(
      "a",
      {
        class: "btn btn-primary pb-cta",
        href: "https://www.digital.gov.eg",
        target: "_blank",
        rel: "noopener noreferrer",
      },
      [el("span", { text: L("portalCta") }), el("span", { class: "ext", "aria-hidden": "true", html: SVG.ext })]
    )
  );
}

function renderChips() {
  const box = $("#chips");
  box.replaceChildren();
  const cats = [{ id: "all", nameAr: "الكل", nameEn: "All" }, ...state.data.categories];
  for (const c of cats) {
    const count =
      c.id === "all"
        ? state.data.services.length
        : state.data.services.filter((s) => s.category === c.id).length;
    box.append(
      el("button", {
        class: `chip${state.category === c.id ? " is-active" : ""}`,
        type: "button",
        text: `${c.id === "all" ? L("all") : pick(c, "name")} (${count})`,
        onclick: () => {
          state.category = c.id;
          renderChips();
          renderServices();
        },
      })
    );
  }
}

function renderServices() {
  const q = normalize(state.query);
  const catName = Object.fromEntries(state.data.categories.map((c) => [c.id, pick(c, "name")]));
  const items = state.data.services.filter(
    (s) => (state.category === "all" || s.category === state.category) && serviceMatches(s, q)
  );

  $("#services-count").textContent = `${items.length} / ${state.data.services.length}`;
  const list = $("#services-list");
  list.replaceChildren();
  $("#no-results").hidden = items.length > 0;

  for (const s of items) {
    list.append(
      el("button", { class: "item", type: "button", onclick: () => goService(s.id) }, [
        el("span", {}, [
          el("span", { class: "item-name", text: pick(s, "name") }),
          el("span", { class: "item-cat", text: ` · ${catName[s.category] || ""}` }),
        ]),
        el("span", { class: "chev", "aria-hidden": "true", text: state.lang === "ar" ? "‹" : "›" }),
      ])
    );
  }
}

function block(titleKey, iconName, children) {
  return el("section", { class: "block" }, [
    el("h3", {}, [icon(iconName), L(titleKey)]),
    ...[].concat(children),
  ]);
}

function renderDetail(s) {
  state.detailId = s.id;
  const body = $("#detail-body");
  body.className = "detail";
  const cat = state.data.categories.find((c) => c.id === s.category);
  const primary = s.links.find((l) => l.kind === "action") || s.links[0];
  const others = s.links.filter((l) => l !== primary);

  const children = [
    el("h2", { id: "detail-title", text: pick(s, "name") }),
    el("p", { class: "cat", text: cat ? pick(cat, "name") : "" }),
  ];

  if (primary) {
    children.push(
      el(
        "a",
        {
          class: "btn btn-primary btn-block",
          href: primary.url,
          target: "_blank",
          rel: "noopener noreferrer",
        },
        [
          el("span", { text: L("openService") }),
          el("span", { class: "ext", "aria-hidden": "true", html: SVG.ext }),
        ]
      )
    );
  } else {
    children.push(el("p", { class: "no-link", text: L("noLink") }));
  }

  children.push(
    block("docs", "docs", el("ul", {}, pick(s, "documents").map((d) => el("li", { text: d })))),

    el("section", { class: "block" }, [
      el("h3", {}, [icon("money"), L("fee")]),
      el("p", {}, [
        el("span", {
          class: `fee-value${s.fee.status === "verified" ? "" : " unknown"}`,
          text: pick(s.fee, "text"),
        }),
        el("span", {
          class: `badge${s.fee.status === "verified" ? " ok" : ""}`,
          text: s.fee.status === "verified" ? L("feeVerified") : L("feeUnverified"),
        }),
      ]),
      ...pick(s.fee, "notes").map((n) => el("p", { class: "source", text: n })),
    ]),

    block("duration", "clock", el("p", { text: pick(s.duration, "text") })),
    block("place", "pin", el("p", { text: pick(s, "authority") })),

    s[`notes${state.lang === "ar" ? "Ar" : "En"}`].length
      ? block("notes", "bulb", el("ul", {}, pick(s, "notes").map((n) => el("li", { text: n }))))
      : null
  );

  if (s.category === "passport") {
    const branches = s.links.find((l) => l.kind === "branches");
    children.push(
      el("section", { class: "block" }, [
        el("h3", {}, [icon("pin"), L("branchesTitle")]),
        el("p", { text: L("branchesNote") }),
        branches
          ? el(
              "a",
              { class: "btn btn-outline btn-block", href: branches.url, target: "_blank", rel: "noopener noreferrer" },
              [el("span", { text: L("branchesCta") }), el("span", { class: "ext", "aria-hidden": "true", html: SVG.ext })]
            )
          : null,
      ])
    );
  }

  if (others.length) {
    children.push(
      el("section", { class: "block" }, [
        el("h3", {}, [icon("link"), L("officialLinks")]),
        el("div", { class: "links" }, others.map((l) => externalLink(l))),
      ])
    );
  }

  children.push(
    el("section", { class: "block" }, [
      el("h3", {}, [icon("link"), L("source")]),
      el("p", {}, [
        el("a", { href: s.source.url, target: "_blank", rel: "noopener noreferrer", text: pick(s.source, "label") }),
      ]),
      el("p", { class: "updated", text: `${L("lastUpdated")}: ${fmtDate(s.updated)}` }),
      el("p", {
        class: "updated",
        text: `${L("linksVerified")}: ${fmtDate(s.links[0]?.verifiedAt || s.updated)}`,
      }),
    ])
  );

  body.replaceChildren(...children);
}

/* ---------- التنقل ---------- */
function show(view) {
  state.view = view;
  for (const v of ["papers", "services", "detail"]) $(`#view-${v}`).hidden = v !== view;
  for (const tab of document.querySelectorAll(".tab")) {
    tab.classList.toggle("is-active", tab.dataset.view === view);
  }
  window.scrollTo({ top: 0, behavior: "instant" });
}

function route() {
  const hash = location.hash.replace(/^#\/?/, "");
  if (hash.startsWith("service/")) {
    const id = hash.slice("service/".length);
    const s = state.data?.services.find((x) => x.id === id);
    if (s) {
      renderDetail(s);
      show("detail");
      return;
    }
  }
  if (hash === "services") {
    show("services");
    return;
  }
  show("papers");
}

function goService(id) {
  location.hash = `#/service/${id}`;
}

/* ---------- الإقلاع ---------- */
async function boot() {
  try {
    const res = await fetch("./data/services.json", { cache: "no-cache" });
    state.data = await res.json();
  } catch {
    $("#services-list").append(el("p", { class: "empty", text: "…" }));
    return;
  }

  const loaded = await loadPapers();
  state.papers = loaded.papers;

  window.__build = await fetch("./build.json", { cache: "no-cache" })
    .then((r) => r.json())
    .catch(() => null);

  applyStaticText();
  renderPortalBanner();
  renderChips();
  renderServices();
  renderPapers();
  renderBuildInfo();

  const btnAlerts = $("#btn-alerts");
  if ("Notification" in window && Notification.permission === "granted") btnAlerts.classList.add("is-on");
  btnAlerts.addEventListener("click", async () => {
    const res2 = await ensureNotificationPermission();
    if (res2 === "granted") {
      btnAlerts.classList.add("is-on");
      const n = await checkExpiryAlerts(state.papers);
      toast(n ? L("toastAlertsOn") : L("toastAlertsOn"));
    } else if (res2 === "denied") toast(L("toastAlertsOff"));
    else if (res2 === "unsupported") toast(L("toastAlertsUnsupported"));
  });

  $("#btn-lang").addEventListener("click", () => setLang(state.lang === "ar" ? "en" : "ar"));

  const dialog = $("#dialog-paper");
  $("#btn-add").addEventListener("click", () => dialog.showModal());
  $("#btn-cancel").addEventListener("click", () => dialog.close());
  $("#form-paper").addEventListener("submit", async (e) => {
    e.preventDefault();
    await addPaper(e.target);
    dialog.close();
  });

  let timer;
  $("#search").addEventListener("input", (e) => {
    clearTimeout(timer);
    const val = e.target.value;
    timer = setTimeout(() => {
      state.query = val;
      renderServices();
    }, 120);
  });

  for (const tab of document.querySelectorAll(".tab")) {
    tab.addEventListener("click", () => {
      location.hash = tab.dataset.view === "services" ? "#/services" : "#/papers";
    });
  }
  $("#btn-back").addEventListener("click", () => {
    if (history.length > 1) history.back();
    else location.hash = "#/services";
  });

  window.addEventListener("hashchange", route);
  route();

  if (loaded.error === "unreadable") toast(L("toastUnreadable"));
  checkExpiryAlerts(state.papers).catch(() => {});

  const splash = document.getElementById("splash");
  if (splash) {
    splash.classList.add("is-hidden");
    setTimeout(() => splash.remove(), 400);
  }

  if ("serviceWorker" in navigator) navigator.serviceWorker.register("./sw.js").catch(() => {});
}

document.addEventListener("DOMContentLoaded", boot);
