/* sw.js — تخزين محلي كامل. مفيش أي طلب شبكة لجهة خارجية. */
const VERSION = "awraqi-v1-__BUILD__";
const ASSETS = [
  "./",
  "./index.html",
  "./privacy.html",
  "./manifest.webmanifest",
  "./css/main.css",
  "./css/fonts.css",
  "./css/cairo-arabic.woff2",
  "./css/cairo-latin.woff2",
  "./js/app.js",
  "./js/i18n.js",
  "./js/store.js",
  "./js/crypto.js",
  "./data/services.json",
  "./icons/icon-192.png",
  "./icons/apple-touch-icon-180.png",
  "./icons/logo-header.png",
  "./icons/icon-512.png",
  "./icons/icon-maskable-512.png",
];

self.addEventListener("install", (event) => {
  event.waitUntil(
    caches.open(VERSION).then((cache) => cache.addAll(ASSETS)).then(() => self.skipWaiting())
  );
});

self.addEventListener("activate", (event) => {
  event.waitUntil(
    caches
      .keys()
      .then((keys) => Promise.all(keys.filter((k) => k !== VERSION).map((k) => caches.delete(k))))
      .then(() => self.clients.claim())
  );
});

self.addEventListener("fetch", (event) => {
  const req = event.request;
  if (req.method !== "GET") return;
  const url = new URL(req.url);
  if (url.origin !== self.location.origin) return; // مفيش أي طلبات خارجية أصلًا

  if (req.mode === "navigate") {
    event.respondWith(
      fetch(req)
        .then((res) => {
          const copy = res.clone();
          caches.open(VERSION).then((c) => c.put("./index.html", copy));
          return res;
        })
        .catch(() => caches.match("./index.html"))
    );
    return;
  }

  // الملفات اللي بتتغير مع كل نشر: الشبكة الأول، والكاش بديل
  const NETWORK_FIRST = ["/build.json", "/data/services.json"];
  if (NETWORK_FIRST.some((p) => url.pathname.endsWith(p))) {
    event.respondWith(
      fetch(req)
        .then((res) => {
          const copy = res.clone();
          caches.open(VERSION).then((c) => c.put(req, copy));
          return res;
        })
        .catch(() => caches.match(req))
    );
    return;
  }

  event.respondWith(
    caches.match(req).then(
      (hit) =>
        hit ||
        fetch(req).then((res) => {
          const copy = res.clone();
          caches.open(VERSION).then((c) => c.put(req, copy));
          return res;
        })
    )
  );
});

self.addEventListener("notificationclick", (event) => {
  event.notification.close();
  event.waitUntil(self.clients.openWindow("./index.html#/papers"));
});
