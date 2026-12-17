// Pingo English — Clean, Human-Crafted Shared Core (with Multi-Pet Switcher & Scanner Support)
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

// 5 Selectable Storybook Companion Pets ("Đổi linh thú")
const KW_PETS = [
  { id: "penguin", name: "Cánh cụt Pingo", foodName: "cá thưởng", desc: "Chăm chỉ, thích đọc phiên âm chuẩn", greet: "Hello! I am Pingo the penguin!" },
  { id: "fox", name: "Cáo nhỏ Foxy", foodName: "quả mọng", desc: "Nhanh nhẹn, giỏi ghép từ vựng", greet: "Hi there! Foxy is ready to learn!" },
  { id: "rabbit", name: "Thỏ trắng Mochi", foodName: "cà rốt", desc: "Nhẹ nhàng, nhớ thẻ hình rất siêu", greet: "Hop hop! Let's practice English!" },
  { id: "cat", name: "Mèo vàng Leo", foodName: "bánh cá", desc: "Tinh mắt, thích quét ảnh tìm đồ vật", greet: "Meow! Let's explore new words!" },
  { id: "owl", name: "Cú mèo Ollie", foodName: "hạt dẻ", desc: "Thông thái, chuyên giải thích câu ví dụ", greet: "Hoot hoot! Let's read together!" }
];

const KW_HATS = [
  { id: "scarf", name: "Khăn len đỏ", cost: 0 },
  { id: "none", name: "Mặc định", cost: 0 },
  { id: "beanie", name: "Mũ len vàng", cost: 2 },
  { id: "glasses", name: "Kính tròn", cost: 4 },
  { id: "beret", name: "Mũ họa sĩ", cost: 6 },
  { id: "grad", name: "Mũ cử nhân", cost: 10 }
];

const KW_STORAGE_KEY = "pingo_english_clean_v2";

function kwLoadStats() {
  const def = {
    kidName: "Minh",
    petType: "penguin",
    stars: 4, games: 0, streak: 0, treats: 3, dailyCorrect: 0, questClaimed: false,
    petXp: 25, petLv: 1, hat: "scarf", ownedHats: ["scarf", "none"],
    scannedWords: [],
    unlockMedium: false, unlockHard: false, progress: {},
    communityBoard: [
      { name: "Minh Khôi", stars: 26, words: 18 },
      { name: "Bảo Ngọc", stars: 21, words: 14 },
      { name: "Gia Huy", stars: 14, words: 10 },
      { name: "Hà Linh", stars: 9, words: 6 }
    ]
  };
  try {
    const raw = localStorage.getItem(KW_STORAGE_KEY) || localStorage.getItem("pingo_english_clean_v1");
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

function kwGetCurrentPet() {
  return KW_PETS.find(p => p.id === kwStats.petType) || KW_PETS[0];
}

function kwGetPetStage(lv) {
  const pet = kwGetCurrentPet();
  return `Cấp ${lv} • ${pet.name}`;
}

// Clean Storybook Multi-Species Companion SVG Builder (Penguin, Fox, Rabbit, Cat, Owl)
function kwBuildPetSvg(petType, hatId, mood) {
  let accSvg = "";
  if (hatId === "scarf") {
    accSvg = `
      <path d="M35,72 Q60,80 85,72" fill="none" stroke="#EF4444" stroke-width="7" stroke-linecap="round"/>
      <rect x="65" y="72" width="9" height="16" rx="4" fill="#EF4444"/>
      <line x1="66" y1="84" x2="73" y2="84" stroke="#FCA5A5" stroke-width="2"/>
    `;
  } else if (hatId === "beanie") {
    accSvg = `
      <path d="M35,31 C37,14 83,14 85,31 Z" fill="#F59E0B"/>
      <rect x="33" y="28" width="54" height="6.5" rx="3.2" fill="#D97706"/>
      <circle cx="60" cy="14" r="5.5" fill="#FDE68A"/>
    `;
  } else if (hatId === "glasses") {
    accSvg = `
      <circle cx="44" cy="51" r="10.5" fill="none" stroke="#334155" stroke-width="2.2"/>
      <circle cx="76" cy="51" r="10.5" fill="none" stroke="#334155" stroke-width="2.2"/>
      <line x1="54.5" y1="51" x2="65.5" y2="51" stroke="#334155" stroke-width="2.2"/>
    `;
  } else if (hatId === "beret") {
    accSvg = `
      <ellipse cx="62" cy="23" rx="23" ry="8.5" transform="rotate(-8 62 23)" fill="#0EA5E9"/>
      <rect x="59" y="12" width="4" height="5" rx="2" fill="#0284C7"/>
    `;
  } else if (hatId === "grad") {
    accSvg = `
      <polygon points="60,11 34,19 60,27 86,19" fill="#1E293B"/>
      <rect x="46" y="22" width="28" height="6.5" rx="3" fill="#334155"/>
      <line x1="81" y1="20" x2="84" y2="30" stroke="#F59E0B" stroke-width="2"/>
      <circle cx="84" cy="31" r="2.4" fill="#F59E0B"/>
    `;
  }

  const eyesSvg = mood === "excited" ? `
    <g class="p-eyes">
      <path d="M38,52 Q44,45 50,52" fill="none" stroke="#1E293B" stroke-width="3" stroke-linecap="round"/>
      <path d="M70,52 Q76,45 82,52" fill="none" stroke="#1E293B" stroke-width="3" stroke-linecap="round"/>
    </g>` : `
    <g class="p-eyes">
      <circle cx="44" cy="51" r="6" fill="#1E293B"/>
      <circle cx="76" cy="51" r="6" fill="#1E293B"/>
      <circle cx="42" cy="49" r="2.2" fill="#FFFFFF"/>
      <circle cx="74" cy="49" r="2.2" fill="#FFFFFF"/>
    </g>`;

  // 1. FOX (Cáo nhỏ Foxy)
  if (petType === "fox") {
    return `
      <svg viewBox="0 0 120 120" width="100%" height="100%" class="mood-${mood}">
        <!-- Fluffy Tail -->
        <ellipse cx="94" cy="86" rx="16" ry="9" transform="rotate(-28 94 86)" fill="#EA580C"/>
        <circle cx="105" cy="79" r="6" fill="#FFF7ED"/>
        <!-- Fox Pointed Ears -->
        <polygon points="27,42 32,14 50,31" fill="#EA580C"/>
        <polygon points="31,38 34,20 46,32" fill="#FED7AA"/>
        <polygon points="93,42 88,14 70,31" fill="#EA580C"/>
        <polygon points="89,38 86,20 74,32" fill="#FED7AA"/>
        <!-- Paws & Arms -->
        <ellipse cx="45" cy="107" rx="10" ry="5" fill="#7C2D12"/>
        <ellipse cx="75" cy="107" rx="10" ry="5" fill="#7C2D12"/>
        <ellipse class="p-wing-l" cx="23" cy="70" rx="8" ry="16" transform="rotate(20 23 70)" fill="#EA580C"/>
        <ellipse class="p-wing-r" cx="97" cy="70" rx="8" ry="16" transform="rotate(-20 97 70)" fill="#EA580C"/>
        <!-- Body & Cream Belly -->
        <ellipse cx="60" cy="66" rx="35" ry="41" fill="#EA580C"/>
        <ellipse cx="60" cy="78" rx="22" ry="25" fill="#FFF7ED"/>
        <!-- Cream Cheek Fur -->
        <ellipse cx="38" cy="58" rx="16" ry="11" fill="#FFF7ED"/>
        <ellipse cx="82" cy="58" rx="16" ry="11" fill="#FFF7ED"/>
        <ellipse cx="60" cy="60" rx="18" ry="11" fill="#FFF7ED"/>
        <ellipse cx="34" cy="60" rx="5" ry="3" fill="#FCA5A5" opacity="0.7"/>
        <ellipse cx="86" cy="60" rx="5" ry="3" fill="#FCA5A5" opacity="0.7"/>
        ${eyesSvg}
        <g class="p-beak">
          <circle cx="60" cy="57" r="4.2" fill="#1E293B"/>
          <path d="M55,62 Q60,66 65,62" fill="none" stroke="#1E293B" stroke-width="2" stroke-linecap="round"/>
        </g>
        ${accSvg}
      </svg>`;
  }

  // 2. RABBIT (Thỏ trắng Mochi)
  if (petType === "rabbit") {
    return `
      <svg viewBox="0 0 120 120" width="100%" height="100%" class="mood-${mood}">
        <!-- Long Bunny Ears -->
        <ellipse cx="44" cy="21" rx="8.5" ry="20" transform="rotate(-8 44 21)" fill="#F8FAFC" stroke="#CBD5E1" stroke-width="2"/>
        <ellipse cx="44" cy="22" rx="4.5" ry="13" transform="rotate(-8 44 22)" fill="#FBCFE8"/>
        <ellipse cx="76" cy="21" rx="8.5" ry="20" transform="rotate(8 76 21)" fill="#F8FAFC" stroke="#CBD5E1" stroke-width="2"/>
        <ellipse cx="76" cy="22" rx="4.5" ry="13" transform="rotate(8 76 22)" fill="#FBCFE8"/>
        <!-- Feet & Arms -->
        <ellipse cx="45" cy="107" rx="11" ry="5" fill="#F1F5F9" stroke="#CBD5E1" stroke-width="1.5"/>
        <ellipse cx="75" cy="107" rx="11" ry="5" fill="#F1F5F9" stroke="#CBD5E1" stroke-width="1.5"/>
        <ellipse class="p-wing-l" cx="23" cy="70" rx="8" ry="15" transform="rotate(18 23 70)" fill="#F8FAFC" stroke="#CBD5E1" stroke-width="1.8"/>
        <ellipse class="p-wing-r" cx="97" cy="70" rx="8" ry="15" transform="rotate(-18 97 70)" fill="#F8FAFC" stroke="#CBD5E1" stroke-width="1.8"/>
        <!-- Plump White Bunny Body -->
        <ellipse cx="60" cy="67" rx="35" ry="40" fill="#FFFFFF" stroke="#CBD5E1" stroke-width="2"/>
        <ellipse cx="60" cy="79" rx="20" ry="22" fill="#FDF2F8"/>
        <ellipse cx="34" cy="59" rx="6" ry="3.5" fill="#F9A8D4" opacity="0.75"/>
        <ellipse cx="86" cy="59" rx="6" ry="3.5" fill="#F9A8D4" opacity="0.75"/>
        ${eyesSvg}
        <g class="p-beak">
          <ellipse cx="60" cy="57" rx="4" ry="3" fill="#F472B6"/>
          <path d="M56,61 Q60,65 64,61" fill="none" stroke="#64748B" stroke-width="1.8" stroke-linecap="round"/>
        </g>
        ${accSvg}
      </svg>`;
  }

  // 3. CAT (Mèo vàng Leo)
  if (petType === "cat") {
    return `
      <svg viewBox="0 0 120 120" width="100%" height="100%" class="mood-${mood}">
        <!-- Cat Tail -->
        <path d="M90,92 Q108,84 104,66" fill="none" stroke="#F59E0B" stroke-width="8" stroke-linecap="round"/>
        <!-- Cat Ears -->
        <polygon points="28,44 31,18 50,32" fill="#F59E0B"/>
        <polygon points="32,40 34,24 46,33" fill="#FDE68A"/>
        <polygon points="92,44 89,18 70,32" fill="#F59E0B"/>
        <polygon points="88,40 86,24 74,33" fill="#FDE68A"/>
        <!-- Paws -->
        <ellipse cx="45" cy="107" rx="10" ry="5" fill="#FEF3C7" stroke="#D97706" stroke-width="1.2"/>
        <ellipse cx="75" cy="107" rx="10" ry="5" fill="#FEF3C7" stroke="#D97706" stroke-width="1.2"/>
        <ellipse class="p-wing-l" cx="23" cy="70" rx="8" ry="15" transform="rotate(20 23 70)" fill="#F59E0B"/>
        <ellipse class="p-wing-r" cx="97" cy="70" rx="8" ry="15" transform="rotate(-20 97 70)" fill="#F59E0B"/>
        <!-- Body -->
        <ellipse cx="60" cy="66" rx="35" ry="41" fill="#FBBF24"/>
        <ellipse cx="60" cy="77" rx="22" ry="25" fill="#FFFBEB"/>
        <!-- Forehead Tabby Stripes -->
        <line x1="55" y1="30" x2="55" y2="37" stroke="#D97706" stroke-width="2.5" stroke-linecap="round"/>
        <line x1="60" y1="28" x2="60" y2="37" stroke="#D97706" stroke-width="2.5" stroke-linecap="round"/>
        <line x1="65" y1="30" x2="65" y2="37" stroke="#D97706" stroke-width="2.5" stroke-linecap="round"/>
        <!-- Whiskers & Cheeks -->
        <line x1="20" y1="56" x2="33" y2="57" stroke="#92400E" stroke-width="1.6" stroke-linecap="round"/>
        <line x1="20" y1="62" x2="33" y2="61" stroke="#92400E" stroke-width="1.6" stroke-linecap="round"/>
        <line x1="87" y1="57" x2="100" y2="56" stroke="#92400E" stroke-width="1.6" stroke-linecap="round"/>
        <line x1="87" y1="61" x2="100" y2="62" stroke="#92400E" stroke-width="1.6" stroke-linecap="round"/>
        <ellipse cx="36" cy="60" rx="5" ry="3" fill="#FCA5A5" opacity="0.7"/>
        <ellipse cx="84" cy="60" rx="5" ry="3" fill="#FCA5A5" opacity="0.7"/>
        ${eyesSvg}
        <g class="p-beak">
          <polygon points="56,56 64,56 60,60" fill="#EA580C"/>
          <path d="M54,62 Q57,65 60,61 Q63,65 66,62" fill="none" stroke="#78350F" stroke-width="1.8" stroke-linecap="round"/>
        </g>
        ${accSvg}
      </svg>`;
  }

  // 4. OWL (Cú mèo Ollie)
  if (petType === "owl") {
    return `
      <svg viewBox="0 0 120 120" width="100%" height="100%" class="mood-${mood}">
        <!-- Ear Tufts -->
        <polygon points="30,36 25,18 43,27" fill="#785A46"/>
        <polygon points="90,36 95,18 77,27" fill="#785A46"/>
        <!-- Feet & Wings -->
        <ellipse cx="46" cy="107" rx="10" ry="5" fill="#F59E0B"/>
        <ellipse cx="74" cy="107" rx="10" ry="5" fill="#F59E0B"/>
        <ellipse class="p-wing-l" cx="22" cy="69" rx="9" ry="19" transform="rotate(16 22 69)" fill="#654938"/>
        <ellipse class="p-wing-r" cx="98" cy="69" rx="9" ry="19" transform="rotate(-16 98 69)" fill="#654938"/>
        <!-- Round Owl Body -->
        <ellipse cx="60" cy="66" rx="36" ry="41" fill="#8B6B55"/>
        <ellipse cx="60" cy="80" rx="23" ry="23" fill="#F5EFEA"/>
        <!-- Feather Scallops on Belly -->
        <path d="M48,78 Q52,82 56,78 M64,78 Q68,82 72,78 M56,87 Q60,91 64,87" fill="none" stroke="#C5B4A5" stroke-width="2" stroke-linecap="round"/>
        <!-- Large Owl Eye Discs -->
        <circle cx="44" cy="51" r="14" fill="#FAF6F2"/>
        <circle cx="76" cy="51" r="14" fill="#FAF6F2"/>
        ${eyesSvg}
        <g class="p-beak">
          <polygon points="55,56 65,56 60,64" fill="#F59E0B"/>
        </g>
        ${accSvg}
      </svg>`;
  }

  // 5. DEFAULT: PENGUIN (Cánh cụt Pingo)
  return `
    <svg viewBox="0 0 120 120" width="100%" height="100%" class="mood-${mood}">
      <ellipse cx="45" cy="107" rx="11" ry="5" fill="#F59E0B"/>
      <ellipse cx="75" cy="107" rx="11" ry="5" fill="#F59E0B"/>
      <ellipse class="p-wing-l" cx="22" cy="68" rx="8.5" ry="18" transform="rotate(20 22 68)" fill="#3B5978"/>
      <ellipse class="p-wing-r" cx="98" cy="68" rx="8.5" ry="18" transform="rotate(-20 98 68)" fill="#3B5978"/>
      <ellipse cx="60" cy="64" rx="36" ry="43" fill="#3B5978"/>
      <path d="M30,55 C30,38 47,36 60,46 C73,36 90,38 90,55 C90,84 81,103 60,103 C39,103 30,84 30,55 Z" fill="#FFFFFF"/>
      <ellipse cx="35" cy="59" rx="5.5" ry="3.2" fill="#FCA5A5" opacity="0.7"/>
      <ellipse cx="85" cy="59" rx="5.5" ry="3.2" fill="#FCA5A5" opacity="0.7"/>
      ${eyesSvg}
      <g class="p-beak">
        <ellipse cx="60" cy="58" rx="7.5" ry="4.8" fill="#F59E0B"/>
      </g>
      ${accSvg}
    </svg>
  `;
}

// Keep backward-compatible alias
function kwBuildChibiPingoSvg(hatId, mood) {
  return kwBuildPetSvg(kwStats.petType || "penguin", hatId, mood);
}

const KW_ICONS = {
  home: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 10.5L12 3l9 7.5"/><path d="M5 9.5V20h14V9.5"/></svg>`,
  scan: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><path d="M23 19a2 2 0 0 1-2 2H3a2 2 0 0 1-2-2V8a2 2 0 0 1 2-2h4l2-3h6l2 3h4a2 2 0 0 1 2 2z"/><circle cx="12" cy="13" r="4"/></svg>`,
  pet: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="13" r="8"/><circle cx="9.5" cy="11" r="1" fill="currentColor"/><circle cx="14.5" cy="11" r="1" fill="currentColor"/><path d="M10 15c1.2 1 2.8 1 4 0"/></svg>`,
  games: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="6" width="18" height="12" rx="4"/><path d="M8 10v4M6 12h4"/><circle cx="15.5" cy="11" r="1" fill="currentColor"/><circle cx="17.5" cy="13" r="1" fill="currentColor"/></svg>`,
  awards: `<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="9" r="6"/><path d="M8.5 14L7 21l5-2.5L17 21l-1.5-7"/></svg>`,
  star: `<svg width="15" height="15" viewBox="0 0 24 24" fill="#F59E0B"><path d="M12 2l3.1 6.3 6.9 1-5 4.9 1.2 6.8L12 17.8 5.8 21l1.2-6.8-5-4.9 6.9-1z"/></svg>`,
  fish: `<svg width="15" height="15" viewBox="0 0 24 24" fill="#0EA5E9"><path d="M12 6c4.5 0 8 3 9.5 6-1.5 3-5 6-9.5 6-2.8 0-5.3-1.2-7.2-3L2 17V7l2.8 2C6.7 7.2 9.2 6 12 6z"/></svg>`
};

function kwRefreshSprites() {
  const svg = kwBuildPetSvg(kwStats.petType || "penguin", kwStats.hat, kwMood);
  document.querySelectorAll(".js-pingo-sprite").forEach(el => { el.innerHTML = svg; });
  const sb = document.getElementById("kwTopCurrencies");
  if (sb) {
    sb.innerHTML = `
      <span class="stat-chip" title="Thức ăn thưởng cho linh thú">${KW_ICONS.fish} ${kwStats.treats}</span>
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
    { id: "HOME", href: "./index.html", ic: KW_ICONS.home, label: "Trang chủ", short: "Trang chủ" },
    { id: "SCAN", href: "./quet-anh.html", ic: KW_ICONS.scan, label: "Quét ảnh", short: "Quét ảnh" },
    { id: "PET", href: "./linh-thu.html", ic: KW_ICONS.pet, label: "Đổi linh thú", short: "Linh thú" },
    { id: "GAMES", href: "./tro-choi.html", ic: KW_ICONS.games, label: "Trò chơi", short: "Trò chơi" },
    { id: "AWARDS", href: "./thanh-tich.html", ic: KW_ICONS.awards, label: "Tiến độ", short: "Tiến độ" }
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
      ${p.ic}<span>${p.short}</span>
    </a>
  `).join("");
  document.body.appendChild(mobNav);

  if (showFloatMascot) {
    const fl = document.createElement("div");
    fl.className = "mascot-float";
    fl.id = "kwFloatMascot";
    fl.title = "Kéo để di chuyển • Bấm để xem gợi ý hoặc đổi linh thú";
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
        const pet = kwGetCurrentPet();
        if (window.kwHintFn) window.kwHintFn();
        else kwShowBubble(`${pet.name}: Chào ${kwStats.kidName}! Vào mục "Đổi linh thú" hoặc "Quét ảnh" để khám phá nhé.`);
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
