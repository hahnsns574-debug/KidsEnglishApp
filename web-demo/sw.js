const CACHE_NAME = "pingo-english-clean-v11";
const ASSETS = [
  "./",
  "./index.html",
  "./tu-dien.html",
  "./tro-choi.html",
  "./luyen-noi.html",
  "./quet-anh.html",
  "./linh-thu.html",
  "./ghi-chu.html",
  "./thanh-tich.html",
  "./styles.css",
  "./vocab-bank.js",
  "./app-core.js",
  "./art-banner.jpg",
  "./art-study.jpg",
  "./art-cabin.jpg",
  "./art-games.jpg",
  "./pet-mochi.jpg",
  "./manifest.json",
  "./icon.svg"
];

self.addEventListener("install", event => {
  event.waitUntil(
    caches.open(CACHE_NAME).then(cache => cache.addAll(ASSETS)).then(() => self.skipWaiting())
  );
});

self.addEventListener("activate", event => {
  event.waitUntil(
    caches.keys().then(keys =>
      Promise.all(keys.filter(k => k !== CACHE_NAME).map(k => caches.delete(k)))
    ).then(() => self.clients.claim())
  );
});

self.addEventListener("fetch", event => {
  if (event.request.method !== "GET") return;
  const url = new URL(event.request.url);
  if (url.origin !== self.location.origin) return;
  event.respondWith(
    fetch(event.request)
      .then(resp => {
        const clone = resp.clone();
        caches.open(CACHE_NAME).then(cache => cache.put(event.request, clone)).catch(() => {});
        return resp;
      })
      .catch(() => caches.match(event.request).then(r => r || caches.match("./index.html")))
  );
});
