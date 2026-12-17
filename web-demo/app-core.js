// Pingo English — Clean, Human-Crafted Shared Core
const KW_WORDS = [
  { id: "cat", en: "CAT", vi: "Con mèo", ipa: "/kæt/", emoji: "🐱", topic: "ANIMALS", diff: "EASY", pairs: ["hat"], exEn: "The cat is sleeping on the chair.", exVi: "Con mèo đang nằm ngủ trên ghế." },
  { id: "dog", en: "DOG", vi: "Con chó", ipa: "/dɔːɡ/", emoji: "🐶", topic: "ANIMALS", diff: "EASY", pairs: [], exEn: "My dog likes playing in the yard.", exVi: "Chú chó của mình thích chơi ngoài sân." },
  { id: "bee", en: "BEE", vi: "Con ong", ipa: "/biː/", emoji: "🐝", topic: "ANIMALS", diff: "EASY", pairs: [], exEn: "Bees collect nectar from flowers.", exVi: "Ong hút mật từ những bông hoa." },
  { id: "pig", en: "PIG", vi: "Con lợn", ipa: "/pɪɡ/", emoji: "🐷", topic: "ANIMALS", diff: "EASY", pairs: [], exEn: "The little pig lives on a farm.", exVi: "Chú lợn nhỏ sống ở nông trại." },
  { id: "red", en: "RED", vi: "Màu đỏ", ipa: "/red/", emoji: "🔴", topic: "COLORS", diff: "EASY", pairs: ["bed"], exEn: "She has a red backpack.", exVi: "Bạn ấy có một chiếc cặp màu đỏ." },
  { id: "blue", en: "BLUE", vi: "Xanh dương", ipa: "/bluː/", emoji: "🔵", topic: "COLORS", diff: "EASY", pairs: [], exEn: "The sky is clear and blue.", exVi: "Bầu trời trong và xanh." },
  { id: "hat", en: "HAT", vi: "Cái mũ", ipa: "/hæt/", emoji: "👒", topic: "OBJECTS", diff: "EASY", pairs: ["cat"], exEn: "Put on your hat before going out.", exVi: "Hãy đội mũ trước khi ra ngoài nhé." },
  { id: "bed", en: "BED", vi: "Cái giường", ipa: "/bed/", emoji: "🛏️", topic: "OBJECTS", diff: "EASY", pairs: ["red"], exEn: "I make my bed every morning.", exVi: "Mình gấp chăn màn mỗi sáng." },
  { id: "pen", en: "PEN", vi: "Bút mực", ipa: "/pen/", emoji: "🖊️", topic: "OBJECTS", diff: "EASY", pairs: ["pan"], exEn: "Can I borrow your pen?", exVi: "Cho mình mượn cây bút nhé?" },
  { id: "pan", en: "PAN", vi: "Cái chảo", ipa: "/pæn/", emoji: "🍳", topic: "OBJECTS", diff: "EASY", pairs: ["pen"], exEn: "Dad fries eggs in a pan.", exVi: "Bố ốp trứng trong chảo." },
  { id: "pear", en: "PEAR", vi: "Quả lê", ipa: "/peər/", emoji: "🍐", topic: "FRUITS", diff: "EASY", pairs: [], exEn: "This pear is sweet and crisp.", exVi: "Quả lê này ngọt và giòn." },
  { id: "mom", en: "MOM", vi: "Mẹ", ipa: "/mɒm/", emoji: "👩", topic: "FAMILY", diff: "EASY", pairs: ["dad"], exEn: "Mom cooks dinner for our family.", exVi: "Mẹ nấu bữa tối cho cả nhà." },
  { id: "dad", en: "DAD", vi: "Bố", ipa: "/dæd/", emoji: "👨", topic: "FAMILY", diff: "EASY", pairs: ["mom"], exEn: "Dad takes me to school.", exVi: "Bố chở mình đi học." },
  { id: "one", en: "ONE", vi: "Số một", ipa: "/wʌn/", emoji: "1️⃣", topic: "NUMBERS", diff: "EASY", pairs: [], exEn: "There is one apple on the plate.", exVi: "Có một quả táo trên đĩa." },
  { id: "two", en: "TWO", vi: "Số hai", ipa: "/tuː/", emoji: "2️⃣", topic: "NUMBERS", diff: "EASY", pairs: [], exEn: "I have two sisters.", exVi: "Mình có hai người chị." },
  { id: "eye", en: "EYE", vi: "Đôi mắt", ipa: "/aɪ/", emoji: "👁️", topic: "BODY", diff: "EASY", pairs: ["ear"], exEn: "Wash your face and eyes.", exVi: "Hãy rửa mặt sạch nhé." },
  { id: "ear", en: "EAR", vi: "Cái tai", ipa: "/ɪər/", emoji: "👂", topic: "BODY", diff: "EASY", pairs: ["eye"], exEn: "Rabbits have two long ears.", exVi: "Con thỏ có hai cái tai dài." },

  { id: "apple", en: "APPLE", vi: "Quả táo", ipa: "/ˈæp.əl/", emoji: "🍎", topic: "FRUITS", diff: "MEDIUM", pairs: [], exEn: "Would you like a slice of apple?", exVi: "Bạn có muốn ăn một miếng táo không?" },
  { id: "grape", en: "GRAPE", vi: "Quả nho", ipa: "/ɡreɪp/", emoji: "🍇", topic: "FRUITS", diff: "MEDIUM", pairs: [], exEn: "Wash the grapes before eating.", exVi: "Hãy rửa nho trước khi ăn." },
  { id: "mango", en: "MANGO", vi: "Quả xoài", ipa: "/ˈmæŋ.ɡəʊ/", emoji: "🥭", topic: "FRUITS", diff: "MEDIUM", pairs: [], exEn: "Ripe mangoes are yellow and sweet.", exVi: "Xoài chín có màu vàng và vị ngọt." },
  { id: "tiger", en: "TIGER", vi: "Con hổ", ipa: "/ˈtaɪ.ɡər/", emoji: "🐯", topic: "ANIMALS", diff: "MEDIUM", pairs: [], exEn: "Tigers live in the forest.", exVi: "Hổ sống ở trong rừng." },
  { id: "sheep", en: "SHEEP", vi: "Con cừu", ipa: "/ʃiːp/", emoji: "🐑", topic: "ANIMALS", diff: "MEDIUM", pairs: ["ship"], exEn: "The sheep are eating grass.", exVi: "Đàn cừu đang gặm cỏ." },
  { id: "ship", en: "SHIP", vi: "Con tàu", ipa: "/ʃɪp/", emoji: "🚢", topic: "OBJECTS", diff: "MEDIUM", pairs: ["sheep"], exEn: "A large ship crossed the ocean.", exVi: "Con tàu lớn vượt qua đại dương." },
  { id: "green", en: "GREEN", vi: "Xanh lá", ipa: "/ɡriːn/", emoji: "🟢", topic: "COLORS", diff: "MEDIUM", pairs: [], exEn: "Young leaves are bright green.", exVi: "Lá non có màu xanh lá tươi." },
  { id: "sister", en: "SISTER", vi: "Chị / Em gái", ipa: "/ˈsɪs.tər/", emoji: "👧", topic: "FAMILY", diff: "MEDIUM", pairs: [], exEn: "My sister helps me with homework.", exVi: "Chị gái giúp mình làm bài tập." },
  { id: "three", en: "THREE", vi: "Số ba", ipa: "/θriː/", emoji: "3️⃣", topic: "NUMBERS", diff: "MEDIUM", pairs: [], exEn: "There are three books on the desk.", exVi: "Có ba quyển sách trên bàn." },
  { id: "hand", en: "HAND", vi: "Bàn tay", ipa: "/hænd/", emoji: "🖐️", topic: "BODY", diff: "MEDIUM", pairs: [], exEn: "Wash your hands before meals.", exVi: "Rửa tay sạch trước bữa ăn nhé." },
  { id: "nose", en: "NOSE", vi: "Cái mũi", ipa: "/nəʊz/", emoji: "👃", topic: "BODY", diff: "MEDIUM", pairs: [], exEn: "Dogs have a very good nose.", exVi: "Loài chó có khứu giác rất thính." },

  { id: "banana", en: "BANANA", vi: "Quả chuối", ipa: "/bəˈnɑː.nə/", emoji: "🍌", topic: "FRUITS", diff: "HARD", pairs: [], exEn: "I eat a banana for breakfast.", exVi: "Mình ăn một quả chuối vào bữa sáng." },
  { id: "orange", en: "ORANGE", vi: "Quả cam", ipa: "/ˈɒr.ɪndʒ/", emoji: "🍊", topic: "FRUITS", diff: "HARD", pairs: [], exEn: "Orange juice has lots of vitamin C.", exVi: "Nước cam có nhiều vitamin C." },
  { id: "monkey", en: "MONKEY", vi: "Con khỉ", ipa: "/ˈmʌŋ.ki/", emoji: "🐵", topic: "ANIMALS", diff: "HARD", pairs: [], exEn: "The monkey swings from tree to tree.", exVi: "Chú khỉ chuyền từ cành này sang cành khác." },
  { id: "rabbit", en: "RABBIT", vi: "Con thỏ", ipa: "/ˈræb.ɪt/", emoji: "🐰", topic: "ANIMALS", diff: "HARD", pairs: [], exEn: "Rabbits like eating carrots.", exVi: "Thỏ rất thích ăn cà rốt." },
  { id: "yellow", en: "YELLOW", vi: "Màu vàng", ipa: "/ˈjel.əʊ/", emoji: "🟡", topic: "COLORS", diff: "HARD", pairs: [], exEn: "Sunflowers have yellow petals.", exVi: "Hoa hướng dương có cánh màu vàng." },
  { id: "pencil", en: "PENCIL", vi: "Bút chì", ipa: "/ˈpen.səl/", emoji: "✏️", topic: "OBJECTS", diff: "HARD", pairs: ["pen"], exEn: "Sharpen your pencil before drawing.", exVi: "Hãy gọt bút chì trước khi vẽ." },
  { id: "brother", en: "BROTHER", vi: "Anh / Em trai", ipa: "/ˈbrʌð.ər/", emoji: "👦", topic: "FAMILY", diff: "HARD", pairs: [], exEn: "My brother rides his bike to school.", exVi: "Anh trai mình đạp xe đi học." },
  { id: "eight", en: "EIGHT", vi: "Số tám", ipa: "/eɪt/", emoji: "8️⃣", topic: "NUMBERS", diff: "HARD", pairs: [], exEn: "School starts at eight o'clock.", exVi: "Lớp học bắt đầu lúc tám giờ." },
  { id: "mouth", en: "MOUTH", vi: "Cái miệng", ipa: "/maʊθ/", emoji: "👄", topic: "BODY", diff: "HARD", pairs: [], exEn: "Cover your mouth when you yawn.", exVi: "Nhớ che miệng khi ngáp nhé." }
];

const KW_HATS = [
  { id: "scarf", name: "Khăn len đỏ", cost: 0 },
  { id: "none", name: "Mặc định", cost: 0 },
  { id: "beanie", name: "Mũ len vàng", cost: 2 },
  { id: "glasses", name: "Kính tròn", cost: 4 },
  { id: "beret", name: "Mũ họa sĩ", cost: 6 },
  { id: "grad", name: "Mũ cử nhân", cost: 10 }
];

const KW_STORAGE_KEY = "pingo_english_clean_v1";

function kwLoadStats() {
  const def = {
    kidName: "Minh",
    stars: 4, games: 0, streak: 0, treats: 3, dailyCorrect: 0, questClaimed: false,
    petXp: 25, petLv: 1, hat: "scarf", ownedHats: ["scarf", "none"],
    unlockMedium: false, unlockHard: false, progress: {},
    communityBoard: [
      { name: "Minh Khôi", stars: 26, words: 18 },
      { name: "Bảo Ngọc", stars: 21, words: 14 },
      { name: "Gia Huy", stars: 14, words: 10 },
      { name: "Hà Linh", stars: 9, words: 6 }
    ]
  };
  try {
    const raw = localStorage.getItem(KW_STORAGE_KEY);
    if (raw) return { ...def, ...JSON.parse(raw) };
  } catch {}
  return def;
}

function kwSaveStats(st) {
  try { localStorage.setItem(KW_STORAGE_KEY, JSON.stringify(st)); } catch {}
}

window.kwStats = kwLoadStats();
window.kwMood = "happy";
window.kwHintFn = null;
window.kwDeferredPrompt = null;

if ("serviceWorker" in navigator) {
  window.addEventListener("load", () => navigator.serviceWorker.register("./sw.js").catch(() => {}));
}
window.addEventListener("beforeinstallprompt", e => {
  e.preventDefault();
  window.kwDeferredPrompt = e;
});

function kwGetPetStage(lv) {
  if (lv >= 3) return "Cấp 3 • Bạn thân thiết";
  if (lv === 2) return "Cấp 2 • Chăm chỉ";
  return "Cấp 1 • Cánh cụt nhỏ";
}

// Clean, Classic Storybook Baby Penguin (Pingu / Koupen-chan inspired — cozy, zero tacky neon)
function kwBuildChibiPingoSvg(hatId, mood) {
  let accSvg = "";
  if (hatId === "scarf") {
    accSvg = `
      <path d="M35,71 Q60,79 85,71" fill="none" stroke="#EF4444" stroke-width="7" stroke-linecap="round"/>
      <rect x="65" y="71" width="9" height="17" rx="4" fill="#EF4444"/>
      <line x1="66" y1="84" x2="73" y2="84" stroke="#FCA5A5" stroke-width="2"/>
    `;
  } else if (hatId === "beanie") {
    accSvg = `
      <path d="M34,30 C36,12 84,12 86,30 Z" fill="#F59E0B"/>
      <rect x="32" y="27" width="56" height="7" rx="3.5" fill="#D97706"/>
      <circle cx="60" cy="12" r="6" fill="#FDE68A"/>
    `;
  } else if (hatId === "glasses") {
    accSvg = `
      <circle cx="44" cy="51" r="10.5" fill="none" stroke="#475569" stroke-width="2.2"/>
      <circle cx="76" cy="51" r="10.5" fill="none" stroke="#475569" stroke-width="2.2"/>
      <line x1="54.5" y1="51" x2="65.5" y2="51" stroke="#475569" stroke-width="2.2"/>
    `;
  } else if (hatId === "beret") {
    accSvg = `
      <ellipse cx="62" cy="21" rx="24" ry="9" transform="rotate(-8 62 21)" fill="#0EA5E9"/>
      <rect x="59" y="10" width="4" height="5" rx="2" fill="#0284C7"/>
    `;
  } else if (hatId === "grad") {
    accSvg = `
      <polygon points="60,9 34,18 60,26 86,18" fill="#1E293B"/>
      <rect x="46" y="21" width="28" height="7" rx="3" fill="#334155"/>
      <line x1="81" y1="19" x2="84" y2="30" stroke="#F59E0B" stroke-width="2"/>
      <circle cx="84" cy="31" r="2.5" fill="#F59E0B"/>
    `;
  }

  const eyesSvg = mood === "excited" ? `
    <g class="p-eyes">
      <path d="M38,52 Q44,45 50,52" fill="none" stroke="#1E293B" stroke-width="3.2" stroke-linecap="round"/>
      <path d="M70,52 Q76,45 82,52" fill="none" stroke="#1E293B" stroke-width="3.2" stroke-linecap="round"/>
    </g>` : `
    <g class="p-eyes">
      <circle cx="44" cy="51" r="6.2" fill="#1E293B"/>
      <circle cx="76" cy="51" r="6.2" fill="#1E293B"/>
      <circle cx="42" cy="49" r="2.2" fill="#FFFFFF"/>
      <circle cx="74" cy="49" r="2.2" fill="#FFFFFF"/>
    </g>`;

  return `
    <svg viewBox="0 0 120 120" width="100%" height="100%" class="mood-${mood}">
      <!-- Cozy Webbed Feet -->
      <ellipse cx="45" cy="107" rx="11" ry="5" fill="#F59E0B"/>
      <ellipse cx="75" cy="107" rx="11" ry="5" fill="#F59E0B"/>
      <!-- Flippers -->
      <ellipse class="p-wing-l" cx="22" cy="68" rx="8.5" ry="18" transform="rotate(20 22 68)" fill="#3B5978"/>
      <ellipse class="p-wing-r" cx="98" cy="68" rx="8.5" ry="18" transform="rotate(-20 98 68)" fill="#3B5978"/>
      <!-- Round Slate-Blue Penguin Coat -->
      <ellipse cx="60" cy="64" rx="36" ry="43" fill="#3B5978"/>
      <!-- Warm Cream-White Belly & Face -->
      <path d="M30,55 C30,38 47,36 60,46 C73,36 90,38 90,55 C90,84 81,103 60,103 C39,103 30,84 30,55 Z" fill="#FFFFFF"/>
      <!-- Soft Peach Cheeks -->
      <ellipse cx="35" cy="59" rx="5.5" ry="3.2" fill="#FCA5A5" opacity="0.7"/>
      <ellipse cx="85" cy="59" rx="5.5" ry="3.2" fill="#FCA5A5" opacity="0.7"/>
      <!-- Eyes -->
      ${eyesSvg}
      <!-- Rounded Beak -->
      <g class="p-beak">
        <ellipse cx="60" cy="58" rx="7.5" ry="4.8" fill="#F59E0B"/>
      </g>
      <!-- Optional Cozy Accessory -->
      ${accSvg}
    </svg>
  `;
}

// Clean Minimal Flat SVG Icons (no system emoji clutter in navigation)
const KW_ICONS = {
  home: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 10.5L12 3l9 7.5"/><path d="M5 9.5V20h14V9.5"/></svg>`,
  pet: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="13" r="8"/><circle cx="9.5" cy="11" r="1" fill="currentColor"/><circle cx="14.5" cy="11" r="1" fill="currentColor"/><path d="M10 15c1.2 1 2.8 1 4 0"/></svg>`,
  games: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="6" width="18" height="12" rx="4"/><path d="M8 10v4M6 12h4"/><circle cx="15.5" cy="11" r="1" fill="currentColor"/><circle cx="17.5" cy="13" r="1" fill="currentColor"/></svg>`,
  awards: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="9" r="6"/><path d="M8.5 14L7 21l5-2.5L17 21l-1.5-7"/></svg>`,
  star: `<svg width="15" height="15" viewBox="0 0 24 24" fill="#F59E0B"><path d="M12 2l3.1 6.3 6.9 1-5 4.9 1.2 6.8L12 17.8 5.8 21l1.2-6.8-5-4.9 6.9-1z"/></svg>`,
  fish: `<svg width="15" height="15" viewBox="0 0 24 24" fill="#0EA5E9"><path d="M12 6c4.5 0 8 3 9.5 6-1.5 3-5 6-9.5 6-2.8 0-5.3-1.2-7.2-3L2 17V7l2.8 2C6.7 7.2 9.2 6 12 6z"/></svg>`,
  volume: `<svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><polygon points="11 5 6 9 2 9 2 15 6 15 11 19 11 5"/><path d="M15.5 8.5a5 5 0 0 1 0 7"/></svg>`
};

function kwRefreshSprites() {
  const svg = kwBuildChibiPingoSvg(kwStats.hat, kwMood);
  document.querySelectorAll(".js-pingo-sprite").forEach(el => { el.innerHTML = svg; });
  const sb = document.getElementById("kwTopCurrencies");
  if (sb) {
    sb.innerHTML = `
      <span class="stat-chip" title="Cá thưởng cho Pingo">${KW_ICONS.fish} ${kwStats.treats}</span>
      <span class="stat-chip" title="Sao tích lũy">${KW_ICONS.star} ${kwStats.stars}</span>
    `;
  }
}

function kwSetMood(m, ms = 2000) {
  kwMood = m;
  kwRefreshSprites();
  if (m !== "happy" && ms > 0) {
    setTimeout(() => { kwMood = "happy"; kwRefreshSprites(); }, ms);
  }
}

// Sound & Speech
const KwAudioCtx = window.AudioContext || window.webkitAudioContext;
let kwAudio = null;
function kwBeep(freq, dur, type = "sine", delay = 0) {
  if (!KwAudioCtx) return;
  try {
    if (!kwAudio) kwAudio = new KwAudioCtx();
    const o = kwAudio.createOscillator(), g = kwAudio.createGain();
    o.type = type; o.frequency.value = freq;
    g.gain.setValueAtTime(0.11, kwAudio.currentTime + delay);
    g.gain.exponentialRampToValueAtTime(0.001, kwAudio.currentTime + delay + dur);
    o.connect(g); g.connect(kwAudio.destination);
    o.start(kwAudio.currentTime + delay); o.stop(kwAudio.currentTime + delay + dur);
  } catch {}
}
const kwPlayOk = () => { kwBeep(523.25, 0.09); kwBeep(659.25, 0.14, "sine", 0.08); };
const kwPlayChirp = () => { kwBeep(587, 0.07); kwBeep(784, 0.1, "sine", 0.07); };
const kwPlayBad = () => kwBeep(240, 0.18, "triangle");
const kwPlayWin = () => { kwBeep(523, 0.1); kwBeep(659, 0.1, "sine", 0.1); kwBeep(784, 0.2, "sine", 0.2); };

function kwSpeak(text, rate = 0.85) {
  if (!("speechSynthesis" in window)) return;
  try {
    window.speechSynthesis.cancel();
    const u = new SpeechSynthesisUtterance(String(text).toLowerCase());
    u.lang = "en-US"; u.rate = rate;
    kwSetMood("talking", 1200);
    u.onend = () => { kwMood = "happy"; kwRefreshSprites(); };
    window.speechSynthesis.speak(u);
  } catch {}
}

let kwBubbleTimer = null;
function kwShowBubble(msg, ms = 3400) {
  const b = document.getElementById("kwFloatBubble");
  if (!b) return;
  b.textContent = msg;
  b.style.display = "block";
  if (kwBubbleTimer) clearTimeout(kwBubbleTimer);
  kwBubbleTimer = setTimeout(() => { b.style.display = "none"; }, ms);
}

function kwMountShell(activePage, showFloatMascot = true) {
  const pages = [
    { id: "HOME", href: "./index.html", ic: KW_ICONS.home, label: "Trang chủ" },
    { id: "PET", href: "./linh-thu.html", ic: KW_ICONS.pet, label: "Bạn nhỏ Pingo" },
    { id: "GAMES", href: "./tro-choi.html", ic: KW_ICONS.games, label: "Bài học & Trò chơi" },
    { id: "AWARDS", href: "./thanh-tich.html", ic: KW_ICONS.awards, label: "Tiến độ" }
  ];

  const header = document.createElement("header");
  header.className = "site-header";
  header.innerHTML = `
    <div class="header-inner">
      <a class="brand-link" href="./index.html">
        <span class="brand-mark">P</span>
        <span class="brand-title">Pingo English</span>
      </a>
      <nav class="desktop-nav">
        ${pages.map(p => `<a href="${p.href}" class="top-nav-link ${p.id === activePage ? "active" : ""}">${p.ic} <span>${p.label}</span></a>`).join("")}
      </nav>
      <div class="currency-strip" id="kwTopCurrencies"></div>
    </div>
  `;
  document.body.prepend(header);

  const mobNav = document.createElement("nav");
  mobNav.className = "mobile-bottom-nav";
  mobNav.innerHTML = pages.map(p => `
    <a href="${p.href}" class="mob-nav-link ${p.id === activePage ? "active" : ""}">
      ${p.ic}<span>${p.label === "Bài học & Trò chơi" ? "Trò chơi" : p.label === "Bạn nhỏ Pingo" ? "Pingo" : p.label}</span>
    </a>
  `).join("");
  document.body.appendChild(mobNav);

  if (showFloatMascot) {
    const fl = document.createElement("div");
    fl.className = "mascot-float";
    fl.id = "kwFloatMascot";
    fl.title = "Kéo để di chuyển • Bấm để xem gợi ý";
    fl.innerHTML = `
      <div class="mascot-bubble" id="kwFloatBubble" style="display:none"></div>
      <div class="pingo-wrap js-pingo-sprite"></div>
    `;
    document.body.appendChild(fl);

    let drag = false, moved = false, sx = 0, sy = 0, ox = 0, oy = 0;
    fl.addEventListener("pointerdown", e => {
      drag = true; moved = false;
      const rect = fl.getBoundingClientRect();
      sx = e.clientX; sy = e.clientY; ox = rect.left; oy = rect.top;
      fl.style.right = "auto"; fl.style.bottom = "auto";
      fl.style.left = ox + "px"; fl.style.top = oy + "px";
      try { fl.setPointerCapture(e.pointerId); } catch {}
    });
    fl.addEventListener("pointermove", e => {
      if (!drag) return;
      const dx = e.clientX - sx, dy = e.clientY - sy;
      if (Math.abs(dx) > 4 || Math.abs(dy) > 4) moved = true;
      fl.style.left = Math.max(8, Math.min(window.innerWidth - 82, ox + dx)) + "px";
      fl.style.top = Math.max(60, Math.min(window.innerHeight - 135, oy + dy)) + "px";
    });
    fl.addEventListener("pointerup", () => {
      if (!drag) return;
      drag = false;
      if (!moved) {
        kwPlayChirp();
        kwSetMood("excited", 1600);
        if (window.kwHintFn) window.kwHintFn();
        else kwShowBubble(`Chào ${kwStats.kidName}, bấm sang mục "Bạn nhỏ Pingo" nếu cần hỏi từ vựng nhé.`);
      }
    });
  }

  const modal = document.createElement("div");
  modal.id = "kwShareModal";
  modal.className = "modal-bg";
  modal.style.display = "none";
  const publicUrl = "https://hahnsns574-debug.github.io/KidsEnglishApp/";
  modal.innerHTML = `
    <div class="modal-card">
      <div style="font-size:18px;font-weight:800;margin-bottom:6px">Mở trên điện thoại & Chia sẻ</div>
      <p style="font-size:13px;color:var(--muted);margin:0 0 14px">Quét mã QR bằng camera điện thoại hoặc gửi đường dẫn bên dưới cho người học:</p>
      <div style="background:#F8FAFC;border:1.5px solid var(--border);border-radius:16px;padding:12px;display:inline-block">
        <img src="https://api.qrserver.com/v1/create-qr-code/?size=160x160&data=${encodeURIComponent(publicUrl)}" alt="QR" style="width:150px;height:150px;display:block;margin:0 auto" onerror="this.style.display='none'" />
        <div style="font-size:11.5px;font-weight:700;color:var(--blue-dark);margin-top:8px;word-break:break-all">${publicUrl}</div>
      </div>
      <div style="display:flex;gap:8px;margin-top:16px">
        <button class="btn btn-blue" style="flex:1" onclick="kwCopyPublicLink()">Sao chép link</button>
        <button class="btn btn-green" style="flex:1" onclick="kwInstallPwa()">Cài ra màn hình</button>
      </div>
      <div style="margin-top:8px">
        <button class="btn btn-outline" style="width:100%" onclick="document.getElementById('kwShareModal').style.display='none'">Đóng</button>
      </div>
    </div>
  `;
  document.body.appendChild(modal);

  kwRefreshSprites();
}

window.kwOpenShareModal = () => { document.getElementById("kwShareModal").style.display = "flex"; };
window.kwCopyPublicLink = async () => {
  const url = "https://hahnsns574-debug.github.io/KidsEnglishApp/";
  try {
    await navigator.clipboard.writeText(url);
    kwPlayChirp();
    alert("Đã sao chép đường dẫn: " + url);
  } catch {
    prompt("Đường dẫn ứng dụng:", url);
  }
};
window.kwInstallPwa = async () => {
  if (window.kwDeferredPrompt) {
    window.kwDeferredPrompt.prompt();
    await window.kwDeferredPrompt.userChoice;
    window.kwDeferredPrompt = null;
  } else {
    alert("Cách thêm ứng dụng ra màn hình chính:\n- Android (Chrome): Mở menu (⋮) → Thêm vào Màn hình chính.\n- iPhone (Safari): Chọn Chia sẻ → Thêm vào MH chính.");
  }
};
