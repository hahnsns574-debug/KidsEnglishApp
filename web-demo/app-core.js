// Shared Core State, Vocabulary, Living Chibi Pet Pingo SVG, Audio & Layout Shell
const KW_WORDS = [
  { id: "cat", en: "CAT", vi: "Con mèo", ipa: "/kæt/", emoji: "🐱", topic: "ANIMALS", diff: "EASY", pairs: ["hat"], exEn: "The cute cat says meow!", exVi: "Chú mèo dễ thương kêu meo meo!" },
  { id: "dog", en: "DOG", vi: "Con chó", ipa: "/dɔːɡ/", emoji: "🐶", topic: "ANIMALS", diff: "EASY", pairs: [], exEn: "My dog loves to run!", exVi: "Chú cún của mình rất thích chạy!" },
  { id: "bee", en: "BEE", vi: "Con ong", ipa: "/biː/", emoji: "🐝", topic: "ANIMALS", diff: "EASY", pairs: [], exEn: "A little bee makes sweet honey.", exVi: "Chú ong nhỏ làm mật ngọt." },
  { id: "pig", en: "PIG", vi: "Con heo", ipa: "/pɪɡ/", emoji: "🐷", topic: "ANIMALS", diff: "EASY", pairs: [], exEn: "Look at the pink pig!", exVi: "Nhìn chú heo màu hồng kìa!" },
  { id: "red", en: "RED", vi: "Màu đỏ", ipa: "/red/", emoji: "🔴", topic: "COLORS", diff: "EASY", pairs: ["bed"], exEn: "Strawberries are bright red.", exVi: "Những quả dâu có màu đỏ tươi." },
  { id: "blue", en: "BLUE", vi: "Xanh dương", ipa: "/bluː/", emoji: "🔵", topic: "COLORS", diff: "EASY", pairs: [], exEn: "The sunny sky is blue.", exVi: "Bầu trời nắng đẹp màu xanh dương." },
  { id: "hat", en: "HAT", vi: "Cái mũ", ipa: "/hæt/", emoji: "👒", topic: "OBJECTS", diff: "EASY", pairs: ["cat"], exEn: "Pingo wears a cute hat!", exVi: "Pingo đội một chiếc mũ xinh!" },
  { id: "bed", en: "BED", vi: "Cái giường", ipa: "/bed/", emoji: "🛏️", topic: "OBJECTS", diff: "EASY", pairs: ["red"], exEn: "Time to sleep in my cozy bed.", exVi: "Đến giờ ngủ trên chiếc giường êm ái." },
  { id: "pen", en: "PEN", vi: "Bút mực", ipa: "/pen/", emoji: "🖊️", topic: "OBJECTS", diff: "EASY", pairs: ["pan"], exEn: "I write with a blue pen.", exVi: "Mình viết bằng cây bút màu xanh." },
  { id: "pan", en: "PAN", vi: "Cái chảo", ipa: "/pæn/", emoji: "🍳", topic: "OBJECTS", diff: "EASY", pairs: ["pen"], exEn: "Mom cooks eggs in a pan.", exVi: "Mẹ chiên trứng bằng cái chảo." },
  { id: "pear", en: "PEAR", vi: "Quả lê", ipa: "/peər/", emoji: "🍐", topic: "FRUITS", diff: "EASY", pairs: [], exEn: "This green pear is juicy.", exVi: "Quả lê xanh này thật mọng nước." },
  { id: "mom", en: "MOM", vi: "Mẹ", ipa: "/mɒm/", emoji: "👩", topic: "FAMILY", diff: "EASY", pairs: ["dad"], exEn: "I love my mom so much!", exVi: "Con yêu mẹ rất nhiều!" },
  { id: "dad", en: "DAD", vi: "Bố", ipa: "/dæd/", emoji: "👨", topic: "FAMILY", diff: "EASY", pairs: ["mom"], exEn: "My dad reads me a story.", exVi: "Bố đọc truyện cho con nghe." },
  { id: "one", en: "ONE", vi: "Số một", ipa: "/wʌn/", emoji: "1️⃣", topic: "NUMBERS", diff: "EASY", pairs: [], exEn: "I have one cute penguin!", exVi: "Mình có một chú cánh cụt xinh!" },
  { id: "two", en: "TWO", vi: "Số hai", ipa: "/tuː/", emoji: "2️⃣", topic: "NUMBERS", diff: "EASY", pairs: [], exEn: "Clap your two hands!", exVi: "Vỗ hai bàn tay của bé nào!" },
  { id: "eye", en: "EYE", vi: "Đôi mắt", ipa: "/aɪ/", emoji: "👁️", topic: "BODY", diff: "EASY", pairs: ["ear"], exEn: "Close your eyes and dream.", exVi: "Nhắm mắt lại và mơ đẹp nhé." },
  { id: "ear", en: "EAR", vi: "Đôi tai", ipa: "/ɪər/", emoji: "👂", topic: "BODY", diff: "EASY", pairs: ["eye"], exEn: "Rabbits have long ears!", exVi: "Những chú thỏ có đôi tai dài!" },

  { id: "apple", en: "APPLE", vi: "Quả táo", ipa: "/ˈæp.əl/", emoji: "🍎", topic: "FRUITS", diff: "MEDIUM", pairs: [], exEn: "An apple a day keeps you strong!", exVi: "Mỗi ngày một quả táo giúp bé khỏe mạnh!" },
  { id: "grape", en: "GRAPE", vi: "Quả nho", ipa: "/ɡreɪp/", emoji: "🍇", topic: "FRUITS", diff: "MEDIUM", pairs: [], exEn: "Purple grapes taste sweet.", exVi: "Những quả nho tím có vị ngọt." },
  { id: "mango", en: "MANGO", vi: "Quả xoài", ipa: "/ˈmæŋ.ɡəʊ/", emoji: "🥭", topic: "FRUITS", diff: "MEDIUM", pairs: [], exEn: "Yellow mango is my favorite!", exVi: "Xoài chín vàng là món khoái khẩu của mình!" },
  { id: "tiger", en: "TIGER", vi: "Con hổ", ipa: "/ˈtaɪ.ɡər/", emoji: "🐯", topic: "ANIMALS", diff: "MEDIUM", pairs: [], exEn: "The tiger has orange stripes.", exVi: "Chú hổ có những vằn màu cam." },
  { id: "sheep", en: "SHEEP", vi: "Con cừu", ipa: "/ʃiːp/", emoji: "🐑", topic: "ANIMALS", diff: "MEDIUM", pairs: ["ship"], exEn: "The white sheep has soft wool.", exVi: "Chú cừu trắng có bộ lông mềm." },
  { id: "ship", en: "SHIP", vi: "Con tàu", ipa: "/ʃɪp/", emoji: "🚢", topic: "OBJECTS", diff: "MEDIUM", pairs: ["sheep"], exEn: "A big ship sails on the sea.", exVi: "Con tàu lớn lướt trên biển." },
  { id: "green", en: "GREEN", vi: "Xanh lá", ipa: "/ɡriːn/", emoji: "🟢", topic: "COLORS", diff: "MEDIUM", pairs: [], exEn: "Trees and leaves are green.", exVi: "Cây và lá có màu xanh lá." },
  { id: "sister", en: "SISTER", vi: "Chị / Em gái", ipa: "/ˈsɪs.tər/", emoji: "👧", topic: "FAMILY", diff: "MEDIUM", pairs: [], exEn: "My sister shares her toys.", exVi: "Chị gái chia sẻ đồ chơi cùng mình." },
  { id: "three", en: "THREE", vi: "Số ba", ipa: "/θriː/", emoji: "3️⃣", topic: "NUMBERS", diff: "MEDIUM", pairs: [], exEn: "Three little stars in the sky!", exVi: "Ba ngôi sao nhỏ trên bầu trời!" },
  { id: "hand", en: "HAND", vi: "Bàn tay", ipa: "/hænd/", emoji: "🖐️", topic: "BODY", diff: "MEDIUM", pairs: [], exEn: "Wave your hand to Pingo!", exVi: "Vẫy tay chào Pingo nào!" },
  { id: "nose", en: "NOSE", vi: "Cái mũi", ipa: "/nəʊz/", emoji: "👃", topic: "BODY", diff: "MEDIUM", pairs: [], exEn: "Touch your tiny nose!", exVi: "Chạm vào chiếc mũi nhỏ xinh nào!" },

  { id: "banana", en: "BANANA", vi: "Quả chuối", ipa: "/bəˈnɑː.nə/", emoji: "🍌", topic: "FRUITS", diff: "HARD", pairs: [], exEn: "Monkeys love eating bananas!", exVi: "Khỉ con rất thích ăn chuối!" },
  { id: "orange", en: "ORANGE", vi: "Quả cam", ipa: "/ˈɒr.ɪndʒ/", emoji: "🍊", topic: "FRUITS", diff: "HARD", pairs: [], exEn: "Fresh orange juice is yummy!", exVi: "Nước cam tươi ngon tuyệt!" },
  { id: "monkey", en: "MONKEY", vi: "Con khỉ", ipa: "/ˈmʌŋ.ki/", emoji: "🐵", topic: "ANIMALS", diff: "HARD", pairs: [], exEn: "The funny monkey climbs high.", exVi: "Chú khỉ tinh nghịch trèo thật cao." },
  { id: "rabbit", en: "RABBIT", vi: "Con thỏ", ipa: "/ˈræb.ɪt/", emoji: "🐰", topic: "ANIMALS", diff: "HARD", pairs: [], exEn: "A white rabbit hops fast!", exVi: "Chú thỏ trắng nhảy thật nhanh!" },
  { id: "yellow", en: "YELLOW", vi: "Màu vàng", ipa: "/ˈjel.əʊ/", emoji: "🟡", topic: "COLORS", diff: "HARD", pairs: [], exEn: "The bright sun is yellow.", exVi: "Ông mặt trời rực rỡ màu vàng." },
  { id: "pencil", en: "PENCIL", vi: "Bút chì", ipa: "/ˈpen.səl/", emoji: "✏️", topic: "OBJECTS", diff: "HARD", pairs: ["pen"], exEn: "Draw a picture with a pencil.", exVi: "Vẽ tranh bằng chiếc bút chì nhé." },
  { id: "brother", en: "BROTHER", vi: "Anh / Em trai", ipa: "/ˈbrʌð.ər/", emoji: "👦", topic: "FAMILY", diff: "HARD", pairs: [], exEn: "My brother plays soccer with me.", exVi: "Anh trai chơi đá bóng cùng mình." },
  { id: "eight", en: "EIGHT", vi: "Số tám", ipa: "/eɪt/", emoji: "8️⃣", topic: "NUMBERS", diff: "HARD", pairs: [], exEn: "An octopus has eight legs!", exVi: "Bạch tuộc có tới tám cái xúc tu!" },
  { id: "mouth", en: "MOUTH", vi: "Cái miệng", ipa: "/maʊθ/", emoji: "👄", topic: "BODY", diff: "HARD", pairs: [], exEn: "Open your mouth and sing!", exVi: "Mở miệng hát vang nào!" }
];

const KW_HATS = [
  { id: "bow", name: "Nơ Hồng Xinh", icon: "🎀", cost: 0 },
  { id: "none", name: "Chỏm Tuyết Non", icon: "❄️", cost: 0 },
  { id: "flower", name: "Hoa Anh Đào", icon: "🌸", cost: 2 },
  { id: "crown", name: "Vương Miện Vàng", icon: "👑", cost: 3 },
  { id: "berry", name: "Mũ Dâu Ngọt", icon: "🍓", cost: 5 },
  { id: "cool", name: "Kính Siêu Sao", icon: "🕶️", cost: 6 },
  { id: "grad", name: "Mũ Bác Học", icon: "🎓", cost: 8 },
  { id: "halo", name: "Sao Thiên Thần", icon: "🌟", cost: 12 }
];

const KW_STORAGE_KEY = "kids_wonderland_v5_shared";

function kwLoadStats() {
  const def = {
    kidName: "Bé Yêu",
    stars: 4, games: 0, streak: 0, treats: 4, dailyCorrect: 0, questClaimed: false,
    petXp: 30, petLv: 1, hat: "bow", ownedHats: ["bow", "none"],
    unlockMedium: false, unlockHard: false, progress: {},
    communityBoard: [
      { name: "Bé Minh Khôi", stars: 28, petLv: 3, hat: "👑" },
      { name: "Bé Bảo Ngọc", stars: 22, petLv: 2, hat: "🍓" },
      { name: "Bé Thỏ Trắng", stars: 15, petLv: 2, hat: "🌸" },
      { name: "Bé Gia Huy", stars: 9, petLv: 1, hat: "🎓" }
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

function kwGetPetTitle(lv) {
  if (lv >= 4) return "🌈 Thần Thú Cầu Vồng";
  if (lv === 3) return "👑 Hoàng Tử Băng Giá";
  if (lv === 2) return "✨ Linh Thú Sao Băng";
  return "🐣 Cánh Cụt Bé Bỏng";
}

function kwBuildChibiPingoSvg(hatId, mood, petLv) {
  let hatSvg = "";
  let glassesSvg = "";
  if (hatId === "bow") {
    hatSvg = `<g transform="translate(60, 20)"><ellipse cx="-11" cy="0" rx="11" ry="7" transform="rotate(-15 -11 0)" fill="#FF6B9E" stroke="#fff" stroke-width="1.5"/><ellipse cx="11" cy="0" rx="11" ry="7" transform="rotate(15 11 0)" fill="#FF6B9E" stroke="#fff" stroke-width="1.5"/><circle cx="0" cy="0" r="5" fill="#FFCA28" stroke="#fff" stroke-width="1.5"/></g>`;
  } else if (hatId === "flower") {
    hatSvg = `<g transform="translate(75, 22)"><circle cx="0" cy="-6" r="5" fill="#FF8FAB"/><circle cx="6" cy="-1" r="5" fill="#FF8FAB"/><circle cx="3" cy="6" r="5" fill="#FF8FAB"/><circle cx="-4" cy="6" r="5" fill="#FF8FAB"/><circle cx="-6" cy="-1" r="5" fill="#FF8FAB"/><circle cx="0" cy="1" r="4" fill="#FBBF24"/></g>`;
  } else if (hatId === "crown") {
    hatSvg = `<g transform="translate(60, 17)"><polygon points="-16,6 -13,-9 -5,-1 0,-13 5,-1 13,-9 16,6" fill="#FBBF24" stroke="#B45309" stroke-width="1.6" stroke-linejoin="round"/><circle cx="0" cy="-13" r="2.6" fill="#F43F5E"/><circle cx="-13" cy="-9" r="2.2" fill="#38BDF8"/><circle cx="13" cy="-9" r="2.2" fill="#38BDF8"/></g>`;
  } else if (hatId === "berry") {
    hatSvg = `<g transform="translate(60, 21)"><path d="M-20,5 C-18,-14 18,-14 20,5 Z" fill="#FB7185" stroke="#E11D48" stroke-width="1.6"/><circle cx="-8" cy="-1" r="1.6" fill="#FEF08A"/><circle cx="0" cy="-4" r="1.6" fill="#FEF08A"/><circle cx="8" cy="-1" r="1.6" fill="#FEF08A"/><path d="M-6,-9 L0,-15 L6,-9 L0,-7 Z" fill="#34D399"/></g>`;
  } else if (hatId === "cool") {
    hatSvg = `<path d="M55,22 Q58,12 62,21 Q66,14 67,23" fill="#60A5FA" stroke="#3B82F6" stroke-width="1.5"/>`;
    glassesSvg = `<g><rect x="31" y="46" width="22" height="12" rx="4" fill="#0F172A" stroke="#FBBF24" stroke-width="1.8"/><rect x="67" y="46" width="22" height="12" rx="4" fill="#0F172A" stroke="#FBBF24" stroke-width="1.8"/><line x1="53" y1="51" x2="67" y2="51" stroke="#FBBF24" stroke-width="2"/></g>`;
  } else if (hatId === "grad") {
    hatSvg = `<g transform="translate(60, 18)"><polygon points="0,-11 -22,-3 0,4 22,-3" fill="#1E293B" stroke="#475569" stroke-width="1"/><rect x="-11" y="0" width="22" height="6" rx="3" fill="#334155"/><line x1="18" y1="-2" x2="21" y2="8" stroke="#FBBF24" stroke-width="2"/><circle cx="21" cy="9" r="2.5" fill="#FBBF24"/></g>`;
  } else if (hatId === "halo") {
    hatSvg = `<g class="p-halo" transform="translate(60, 13)"><ellipse cx="0" cy="0" rx="19" ry="5.5" fill="none" stroke="#FBBF24" stroke-width="3.5"/><text x="-19" y="-3" font-size="11">✨</text><text x="11" y="-3" font-size="11">✨</text></g>`;
  } else {
    hatSvg = `<path d="M55,22 Q58,12 62,21 Q66,14 67,23" fill="#60A5FA" stroke="#3B82F6" stroke-width="1.5" stroke-linecap="round"/>`;
  }

  const auraSvg = petLv >= 2 ? `<circle cx="60" cy="64" r="50" fill="url(#auraGrad)" opacity="0.6"/>${petLv >= 3 ? `<text x="6" y="34" font-size="13" class="p-halo">⭐</text><text x="98" y="36" font-size="13" class="p-halo">💖</text>` : ""}` : "";
  const eyesSvg = mood === "excited" ? `
    <g class="p-eyes">
      <circle cx="43" cy="53" r="9.5" fill="#1E293B"/><circle cx="77" cy="53" r="9.5" fill="#1E293B"/>
      <polygon points="43,46 45,51 50,51 46,54 47,59 43,56 39,59 40,54 36,51 41,51" fill="#FEF08A"/>
      <polygon points="77,46 79,51 84,51 80,54 81,59 77,56 73,59 74,54 70,51 75,51" fill="#FEF08A"/>
      <circle cx="39" cy="49" r="2.6" fill="#fff"/><circle cx="73" cy="49" r="2.6" fill="#fff"/>
    </g>` : `
    <g class="p-eyes">
      <circle cx="43" cy="53" r="9" fill="#1E293B"/><circle cx="77" cy="53" r="9" fill="#1E293B"/>
      <circle cx="40" cy="49.5" r="3.6" fill="#fff"/><circle cx="46" cy="56" r="1.8" fill="#fff"/>
      <circle cx="74" cy="49.5" r="3.6" fill="#fff"/><circle cx="80" cy="56" r="1.8" fill="#fff"/>
    </g>`;

  return `
    <svg viewBox="0 0 120 122" width="100%" height="100%" class="mood-${mood}">
      <defs>
        <radialGradient id="auraGrad" cx="50%" cy="50%" r="50%"><stop offset="0%" stop-color="#F472B6" stop-opacity="0.48"/><stop offset="65%" stop-color="#38BDF8" stop-opacity="0.22"/><stop offset="100%" stop-color="#fff" stop-opacity="0"/></radialGradient>
        <linearGradient id="bodyGrad" x1="0" y1="0" x2="0" y2="1"><stop offset="0%" stop-color="#60A5FA"/><stop offset="100%" stop-color="#3B82F6"/></linearGradient>
      </defs>
      ${auraSvg}
      <ellipse cx="44" cy="108" rx="11" ry="5.5" fill="#FB923C" stroke="#EA580C" stroke-width="1.2"/>
      <ellipse cx="76" cy="108" rx="11" ry="5.5" fill="#FB923C" stroke="#EA580C" stroke-width="1.2"/>
      <ellipse class="p-wing-l" cx="21" cy="72" rx="9" ry="18" transform="rotate(24 21 72)" fill="url(#bodyGrad)" stroke="#2563EB" stroke-width="1.5"/>
      <ellipse class="p-wing-r" cx="99" cy="72" rx="9" ry="18" transform="rotate(-24 99 72)" fill="url(#bodyGrad)" stroke="#2563EB" stroke-width="1.5"/>
      <ellipse cx="60" cy="67" rx="37" ry="42" fill="url(#bodyGrad)" stroke="#2563EB" stroke-width="1.8"/>
      <path d="M29,56 C29,38 47,36 60,47 C73,36 91,38 91,56 C91,84 82,104 60,104 C38,104 29,84 29,56 Z" fill="#FFFFFF"/>
      <ellipse cx="33" cy="62" rx="6.5" ry="4" fill="#FDA4AF" opacity="0.88"/>
      <ellipse cx="87" cy="62" rx="6.5" ry="4" fill="#FDA4AF" opacity="0.88"/>
      ${eyesSvg}
      ${glassesSvg}
      <g class="p-beak">
        <path d="M53,60 Q60,56 67,60 Q60,68 53,60 Z" fill="#FB923C" stroke="#EA580C" stroke-width="1.1"/>
        ${(mood === "excited" || mood === "talking") ? `<ellipse cx="60" cy="63.5" rx="4" ry="3" fill="#F43F5E"/>` : ""}
      </g>
      <path d="M35,74 Q60,82 85,74" fill="none" stroke="#F472B6" stroke-width="5" stroke-linecap="round"/>
      <polygon points="60,74 62,79 67,79 63,82 64,87 60,84 56,87 57,82 53,79 58,79" fill="#FBBF24" stroke="#B45309" stroke-width="0.9"/>
      ${hatSvg}
    </svg>
  `;
}

function kwRefreshSprites() {
  const svg = kwBuildChibiPingoSvg(kwStats.hat, kwMood, kwStats.petLv);
  document.querySelectorAll(".js-pingo-sprite").forEach(el => { el.innerHTML = svg; });
  const sb = document.getElementById("kwTopCurrencies");
  if (sb) {
    sb.innerHTML = `
      <span class="pill-badge" title="Chuỗi trả lời đúng">🔥 ${kwStats.streak}</span>
      <span class="pill-badge" title="Kẹo dâu nuôi Pingo">🍓 ${kwStats.treats}</span>
      <span class="pill-badge" style="background:#FEF3C7;border-color:#FDE68A" title="Sao vàng">⭐ ${kwStats.stars}</span>
    `;
  }
}

function kwSetMood(m, ms = 2200) {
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
    g.gain.setValueAtTime(0.14, kwAudio.currentTime + delay);
    g.gain.exponentialRampToValueAtTime(0.001, kwAudio.currentTime + delay + dur);
    o.connect(g); g.connect(kwAudio.destination);
    o.start(kwAudio.currentTime + delay); o.stop(kwAudio.currentTime + delay + dur);
  } catch {}
}
const kwPlayOk = () => { kwBeep(587.33, 0.1); kwBeep(783.99, 0.16, "sine", 0.09); };
const kwPlayChirp = () => { kwBeep(660, 0.08); kwBeep(880, 0.11, "sine", 0.08); kwBeep(1046, 0.12, "sine", 0.16); };
const kwPlayBad = () => kwBeep(240, 0.22, "triangle");
const kwPlayWin = () => { kwBeep(523, 0.11); kwBeep(659, 0.11, "sine", 0.11); kwBeep(784, 0.12, "sine", 0.22); kwBeep(1046, 0.25, "sine", 0.34); };

function kwSpeak(text, rate = 0.85) {
  if (!("speechSynthesis" in window)) return;
  try {
    window.speechSynthesis.cancel();
    const u = new SpeechSynthesisUtterance(String(text).toLowerCase());
    u.lang = "en-US"; u.rate = rate;
    kwSetMood("talking", 1300);
    u.onend = () => { kwMood = "happy"; kwRefreshSprites(); };
    window.speechSynthesis.speak(u);
  } catch {}
}

function kwSpawnHearts(x, y, list = ["💖", "✨", "🌸", "⭐"]) {
  for (let i = 0; i < 7; i++) {
    const d = document.createElement("div");
    d.className = "heart-particle";
    d.textContent = list[i % list.length];
    d.style.left = (x + (Math.random() * 70 - 35)) + "px";
    d.style.top = (y + (Math.random() * 30 - 15)) + "px";
    document.body.appendChild(d);
    setTimeout(() => d.remove(), 1200);
  }
}

function kwConfetti() {
  const colors = ["#FBBF24", "#38BDF8", "#34D399", "#FF7EB6", "#A78BFA"];
  for (let i = 0; i < 36; i++) {
    const d = document.createElement("div");
    d.className = "confetti-piece";
    d.style.left = (Math.random() * 96) + "vw";
    d.style.background = colors[i % colors.length];
    d.style.animationDelay = (Math.random() * 0.45) + "s";
    document.body.appendChild(d);
    setTimeout(() => d.remove(), 2200);
  }
}

let kwBubbleTimer = null;
function kwShowBubble(msg, ms = 3800) {
  const b = document.getElementById("kwFloatBubble");
  if (!b) return;
  b.textContent = msg;
  b.style.display = "block";
  if (kwBubbleTimer) clearTimeout(kwBubbleTimer);
  kwBubbleTimer = setTimeout(() => { b.style.display = "none"; }, ms);
}

// Mount Shared 4-Page Header, Bottom Mobile Nav, Floating Mascot & Share/Install Modal
function kwMountShell(activePage, showFloatMascot = true) {
  const pages = [
    { id: "HOME", href: "./index.html", ic: "🏠", label: "Trang chủ" },
    { id: "PET", href: "./linh-thu.html", ic: "🐧", label: "Linh thú" },
    { id: "GAMES", href: "./tro-choi.html", ic: "🎮", label: "Trò chơi" },
    { id: "AWARDS", href: "./thanh-tich.html", ic: "🏆", label: "Thành tích" }
  ];

  const header = document.createElement("header");
  header.className = "site-header";
  header.innerHTML = `
    <div class="header-inner">
      <a class="brand-link" href="./index.html">
        <span style="font-size:24px">🌈</span>
        <span class="brand-title">Kids Wonderland</span>
      </a>
      <nav class="desktop-nav">
        ${pages.map(p => `<a href="${p.href}" class="top-nav-link ${p.id === activePage ? "active" : ""}">${p.ic} ${p.label}</a>`).join("")}
      </nav>
      <div class="currency-strip" id="kwTopCurrencies"></div>
    </div>
  `;
  document.body.prepend(header);

  const mobNav = document.createElement("nav");
  mobNav.className = "mobile-bottom-nav";
  mobNav.innerHTML = pages.map(p => `
    <a href="${p.href}" class="mob-nav-link ${p.id === activePage ? "active" : ""}">
      <span class="ic">${p.ic}</span><span>${p.label}</span>
    </a>
  `).join("");
  document.body.appendChild(mobNav);

  if (showFloatMascot) {
    const fl = document.createElement("div");
    fl.className = "mascot-float";
    fl.id = "kwFloatMascot";
    fl.title = "Kéo Pingo đi chơi • Chạm để gợi ý hoặc vào Vương Quốc Linh Thú!";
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
      fl.style.left = Math.max(8, Math.min(window.innerWidth - 88, ox + dx)) + "px";
      fl.style.top = Math.max(60, Math.min(window.innerHeight - 140, oy + dy)) + "px";
    });
    fl.addEventListener("pointerup", e => {
      if (!drag) return;
      drag = false;
      if (!moved) {
        kwPlayChirp();
        kwSetMood("excited", 1800);
        kwSpawnHearts(e.clientX, e.clientY);
        if (window.kwHintFn) window.kwHintFn();
        else kwShowBubble(`🐧 Chào ${kwStats.kidName}! Vào trang "🐧 Linh thú" để đút 🍓 và chat giọng nói với Pingo nha!`);
      }
    });
  }

  // Share & Mobile Install Modal
  const modal = document.createElement("div");
  modal.id = "kwShareModal";
  modal.className = "modal-bg";
  modal.style.display = "none";
  const publicUrl = "https://hahnsns574-debug.github.io/KidsEnglishApp/";
  modal.innerHTML = `
    <div class="modal-card">
      <div style="font-size:20px;font-weight:900;color:var(--sky-dark)">🌍 Mở Trên Điện Thoại & Chia Sẻ Cộng Đồng</div>
      <p style="font-size:12.5px;color:var(--muted);font-weight:700;margin:6px 0 12px">Ai cũng có thể quét mã QR hoặc mở đường dẫn dưới đây trên Điện thoại & Máy tính (miễn phí, công khai 100%):</p>
      <div style="background:#F8FAFC;border:2px solid #E2E8F0;border-radius:20px;padding:12px;display:inline-block">
        <img src="https://api.qrserver.com/v1/create-qr-code/?size=165x165&data=${encodeURIComponent(publicUrl)}" alt="QR" style="width:155px;height:155px;border-radius:10px;display:block;margin:0 auto" onerror="this.style.display='none'" />
        <div style="font-size:11.5px;font-weight:800;color:var(--sky-dark);margin-top:8px;word-break:break-all">${publicUrl}</div>
      </div>
      <div style="display:flex;gap:8px;margin-top:14px;flex-wrap:wrap">
        <button class="btn-3d btn-sky" style="flex:1" onclick="kwCopyPublicLink()">🔗 Sao chép Link</button>
        <button class="btn-3d btn-mint" style="flex:1" onclick="kwInstallPwa()">📲 Cài App</button>
      </div>
      <div style="margin-top:8px">
        <button class="btn-3d btn-white" style="width:100%" onclick="document.getElementById('kwShareModal').style.display='none'">Đóng</button>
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
    if (navigator.share) {
      await navigator.share({ title: "Kids Wonderland 🌈 • Học Tiếng Anh Cùng Linh Thú Pingo", url });
      return;
    }
    await navigator.clipboard.writeText(url);
    kwPlayChirp();
    alert("Đã sao chép đường dẫn công khai: " + url);
  } catch {
    prompt("Sao chép đường dẫn công khai của App:", url);
  }
};
window.kwInstallPwa = async () => {
  if (window.kwDeferredPrompt) {
    window.kwDeferredPrompt.prompt();
    await window.kwDeferredPrompt.userChoice;
    window.kwDeferredPrompt = null;
  } else {
    alert("Trên Điện thoại:\n• Android (Chrome): Mở menu ⋮ → chọn 'Thêm vào Màn hình chính'.\n• iPhone (Safari): Bấm nút Chia sẻ (⬆️) → chọn 'Thêm vào MH chính'.");
  }
};
