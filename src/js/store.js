// store.js — حفظ أوراق المستخدم محليًا (مشفّرة) + تنبيه الصلاحية.
import { encryptJson, decryptJson, cryptoAvailable } from "./crypto.js";

const DATA_KEY = "awraqi.papers.v1";
const META_KEY = "awraqi.meta.v1";
const NOTIFIED_KEY = "awraqi.notified.v1";

export const ALERT_DAYS = 30;

function readRaw(key) {
  try {
    return JSON.parse(localStorage.getItem(key) || "null");
  } catch {
    return null;
  }
}

export async function loadPapers() {
  const payload = readRaw(DATA_KEY);
  if (!payload) return { papers: [], encrypted: cryptoAvailable() };
  if (payload.encrypted) {
    try {
      const papers = await decryptJson(payload.value);
      return { papers, encrypted: true };
    } catch {
      return { papers: [], encrypted: true, error: "unreadable" };
    }
  }
  return { papers: payload.value || [], encrypted: false };
}

export async function savePapers(papers) {
  if (cryptoAvailable()) {
    const value = await encryptJson(papers);
    localStorage.setItem(DATA_KEY, JSON.stringify({ encrypted: true, value }));
  } else {
    localStorage.setItem(DATA_KEY, JSON.stringify({ encrypted: false, value: papers }));
  }
  localStorage.setItem(META_KEY, JSON.stringify({ savedAt: new Date().toISOString() }));
}

export function daysLeft(expiry) {
  const today = new Date();
  today.setHours(0, 0, 0, 0);
  const end = new Date(expiry + "T00:00:00");
  return Math.round((end - today) / 86400000);
}

export function statusOf(paper) {
  const d = daysLeft(paper.expiry);
  if (d < 0) return { level: "expired", days: d, label: `منتهية من ${Math.abs(d)} يوم` };
  if (d === 0) return { level: "today", days: 0, label: "تنتهي النهارده" };
  if (d <= ALERT_DAYS) return { level: "soon", days: d, label: `باقي ${d} يوم` };
  return { level: "ok", days: d, label: `باقي ${d} يوم` };
}

export async function ensureNotificationPermission() {
  if (!("Notification" in window)) return "unsupported";
  if (Notification.permission === "granted") return "granted";
  if (Notification.permission === "denied") return "denied";
  return await Notification.requestPermission();
}

// تنبيه محلي قبل الانتهاء بشهر — بيتشيك عند كل فتح للتطبيق، وبيمنع التكرار في نفس اليوم.
export async function checkExpiryAlerts(papers) {
  if (!("Notification" in window) || Notification.permission !== "granted") return 0;
  const today = new Date().toISOString().slice(0, 10);
  const notified = readRaw(NOTIFIED_KEY) || {};
  const due = papers.filter((p) => {
    const st = statusOf(p);
    if (st.days > ALERT_DAYS) return false;
    return notified[p.id] !== today;
  });
  if (!due.length) return 0;

  const reg = await navigator.serviceWorker?.getRegistration();
  for (const p of due) {
    const st = statusOf(p);
    const title = st.days < 0 ? `${p.type} منتهية` : `${p.type} قربت تنتهي`;
    const body = st.days < 0 ? `${p.label} — جدّدها.` : `${p.label} — جهّز التجديد.`;
    if (reg?.showNotification) {
      await reg.showNotification(title, { body, icon: "./icons/icon-192.png", tag: p.id });
    } else {
      new Notification(title, { body, icon: "./icons/icon-192.png" });
    }
    notified[p.id] = today;
  }
  localStorage.setItem(NOTIFIED_KEY, JSON.stringify(notified));
  return due.length;
}
