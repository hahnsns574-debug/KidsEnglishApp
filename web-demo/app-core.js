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
if (typeof kwMergePdfVocabInto === "function") kwMergePdfVocabInto(KW_WORDS);

// 5 Selectable Hand-Inked Storybook Companion Pets ("Đổi linh thú")
const KW_PETS = [
  { id: "rabbit", name: "Thỏ trắng Mochi", foodName: "cà rốt", desc: "Nhẹ nhàng, nhớ thẻ hình rất siêu", greet: "Hop hop! Let's practice English together!" },
  { id: "penguin", name: "Cánh cụt Pingo", foodName: "cá thưởng", desc: "Chăm chỉ, thích đọc phiên âm chuẩn", greet: "Hello! I am Pingo the penguin!" },
  { id: "fox", name: "Cáo nhỏ Foxy", foodName: "quả mọng", desc: "Nhanh nhẹn, giỏi ghép từ vựng", greet: "Hi there! Foxy is ready to learn!" },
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
    petType: "rabbit",
    stars: 4, games: 0, streak: 0, treats: 3, dailyCorrect: 0, questClaimed: false,
    petXp: 25, petLv: 1, hat: "none", ownedHats: ["none", "scarf"],
    scannedWords: [],
    favWords: [],
    notes: [],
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

// Hand-Inked Cozy Storybook Companion SVG Builder (Matches Quiet-Place Picture-Book Style)
function kwBuildPetSvg(petType, hatId, mood) {
  const INK = "#423E3A";
  const CREAM = "#FCFBF7";
  const outfitColor = (petType === "fox" || petType === "cat" || petType === "owl") ? "#6C8C82" : "#DF8365";
  const outfitShade = (petType === "fox" || petType === "cat" || petType === "owl") ? "#58766D" : "#C96D51";
  const pawFill = petType === "penguin" ? "#526D7A" : petType === "fox" ? "#D9825B" : petType === "cat" ? "#E8C68A" : petType === "owl" ? "#9A826F" : CREAM;

  let accSvg = "";
  if (hatId === "scarf") {
    const sc = outfitColor === "#DF8365" ? "#5B8C7D" : "#DF8365";
    accSvg = `
      <path d="M40,74 Q60,82 80,74" fill="none" stroke="${sc}" stroke-width="6.5" stroke-linecap="round"/>
      <path d="M40,74 Q60,82 80,74" fill="none" stroke="${INK}" stroke-width="1.6" stroke-linecap="round" opacity="0.5"/>
      <rect x="65" y="75" width="8.5" height="15" rx="3.5" fill="${sc}" stroke="${INK}" stroke-width="2"/>
    `;
  } else if (hatId === "beanie") {
    accSvg = `
      <path d="M38,37 C40,21 80,21 82,37 Z" fill="#D99B52" stroke="${INK}" stroke-width="2.2" stroke-linejoin="round"/>
      <rect x="36" y="34" width="48" height="6" rx="3" fill="#C4853C" stroke="${INK}" stroke-width="2"/>
      <circle cx="60" cy="20" r="4.8" fill="#FBF1E3" stroke="${INK}" stroke-width="2"/>
    `;
  } else if (hatId === "glasses") {
    accSvg = `
      <circle cx="47" cy="55" r="7.5" fill="rgba(255,255,255,0.22)" stroke="${INK}" stroke-width="2"/>
      <circle cx="73" cy="55" r="7.5" fill="rgba(255,255,255,0.22)" stroke="${INK}" stroke-width="2"/>
      <line x1="54.5" y1="55" x2="65.5" y2="55" stroke="${INK}" stroke-width="2"/>
    `;
  } else if (hatId === "beret") {
    accSvg = `
      <ellipse cx="62" cy="31" rx="20" ry="7.5" transform="rotate(-7 62 31)" fill="#6C8C82" stroke="${INK}" stroke-width="2.2"/>
      <line x1="60" y1="21" x2="61" y2="25" stroke="${INK}" stroke-width="2.2" stroke-linecap="round"/>
    `;
  } else if (hatId === "grad") {
    accSvg = `
      <polygon points="60,18 37,25 60,32 83,25" fill="#423E3A" stroke="${INK}" stroke-width="1.8" stroke-linejoin="round"/>
      <rect x="48" y="28" width="24" height="5.5" rx="2.5" fill="#57534E"/>
      <line x1="79" y1="26" x2="82" y2="35" stroke="#D99B52" stroke-width="2" stroke-linecap="round"/>
      <circle cx="82" cy="36" r="2.2" fill="#D99B52"/>
    `;
  }

  const eyesSvg = mood === "excited" ? `
    <g class="p-eyes">
      <path d="M43,55 Q47,50 51,55" fill="none" stroke="${INK}" stroke-width="2.5" stroke-linecap="round"/>
      <path d="M69,55 Q73,50 77,55" fill="none" stroke="${INK}" stroke-width="2.5" stroke-linecap="round"/>
    </g>` : `
    <g class="p-eyes">
      <circle cx="47" cy="55" r="2.8" fill="${INK}"/>
      <circle cx="73" cy="55" r="2.8" fill="${INK}"/>
    </g>`;

  const cheeksSvg = `
    <ellipse cx="40.5" cy="60.5" rx="4.4" ry="2.5" fill="#EDA698" opacity="0.72"/>
    <ellipse cx="79.5" cy="60.5" rx="4.4" ry="2.5" fill="#EDA698" opacity="0.72"/>
  `;

  // Shared Cozy Hand-Inked Sweater / Dress Body (just like the bunny in the reference mockup!)
  const cozyOutfitSvg = `
    <!-- Soft Ground Shadow -->
    <ellipse cx="60" cy="112" rx="24" ry="4.5" fill="#423E3A" opacity="0.12"/>
    <!-- Little Storybook Feet -->
    <ellipse cx="49" cy="107" rx="7.5" ry="4.5" fill="${petType === "penguin" || petType === "owl" ? "#E2A45B" : pawFill}" stroke="${INK}" stroke-width="2.3"/>
    <ellipse cx="71" cy="107" rx="7.5" ry="4.5" fill="${petType === "penguin" || petType === "owl" ? "#E2A45B" : pawFill}" stroke="${INK}" stroke-width="2.3"/>
    <!-- Left & Right Little Sleeves + Paws -->
    <g class="p-wing-l">
      <path d="M41,76 C31,79 27,88 31,94 C35,98 41,94 43,87 Z" fill="${outfitColor}" stroke="${INK}" stroke-width="2.3" stroke-linejoin="round"/>
      <circle cx="31.5" cy="93.5" r="4.2" fill="${pawFill}" stroke="${INK}" stroke-width="2.2"/>
    </g>
    <g class="p-wing-r">
      <path d="M79,76 C89,79 93,88 89,94 C85,98 79,94 77,87 Z" fill="${outfitColor}" stroke="${INK}" stroke-width="2.3" stroke-linejoin="round"/>
      <circle cx="88.5" cy="93.5" r="4.2" fill="${pawFill}" stroke="${INK}" stroke-width="2.2"/>
    </g>
    <!-- Cozy A-line Storybook Sweater / Dress -->
    <path d="M41,74 L36,102 Q60,108 84,102 L79,74 Z" fill="${outfitColor}" stroke="${INK}" stroke-width="2.4" stroke-linejoin="round"/>
    <!-- Tiny Decorative Hem & Pocket Detail -->
    <path d="M37.5,97 Q60,102 82.5,97" fill="none" stroke="${outfitShade}" stroke-width="1.6" opacity="0.6"/>
    <!-- Cream Peter-Pan Collar -->
    <path d="M46,74 Q53,82 60,76 Q67,82 74,74" fill="${CREAM}" stroke="${INK}" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
  `;

  // 1. RABBIT (Thỏ trắng Mochi — Exact Storybook Bunny from Reference Image!)
  if (petType === "rabbit") {
    return `
      <svg viewBox="0 0 120 120" width="100%" height="100%" class="mood-${mood}">
        <!-- Tall Gentle Upright Bunny Ears -->
        <path d="M44,37 C41,11 55,9 55,35 Z" fill="${CREAM}" stroke="${INK}" stroke-width="2.4" stroke-linejoin="round"/>
        <path d="M46.5,33 C45.5,18 52.5,17 52.5,32" fill="none" stroke="#EDA698" stroke-width="3" stroke-linecap="round" opacity="0.65"/>
        <path d="M76,37 C79,11 65,9 65,35 Z" fill="${CREAM}" stroke="${INK}" stroke-width="2.4" stroke-linejoin="round"/>
        <path d="M73.5,33 C74.5,18 67.5,17 67.5,32" fill="none" stroke="#EDA698" stroke-width="3" stroke-linecap="round" opacity="0.65"/>
        ${cozyOutfitSvg}
        <!-- Round Cream Storybook Bunny Head -->
        <ellipse cx="60" cy="54" rx="26.5" ry="22.5" fill="${CREAM}" stroke="${INK}" stroke-width="2.5"/>
        ${cheeksSvg}
        ${eyesSvg}
        <!-- Classic Minimalist Bunny Cross/W Mouth -->
        <g class="p-beak">
          <path d="M57.5,58 L62.5,62 M62.5,58 L57.5,62" fill="none" stroke="${INK}" stroke-width="2" stroke-linecap="round"/>
        </g>
        ${accSvg}
      </svg>`;
  }

  // 2. FOX (Cáo nhỏ Foxy — Hand-Inked Autumn Storybook Fox)
  if (petType === "fox") {
    return `
      <svg viewBox="0 0 120 120" width="100%" height="100%" class="mood-${mood}">
        <!-- Fluffy Tail Peeking Behind -->
        <path d="M78,94 C98,96 108,82 100,72 C93,65 82,78 78,88 Z" fill="#D9825B" stroke="${INK}" stroke-width="2.3" stroke-linejoin="round"/>
        <path d="M97,73 C102,75 103,81 98,84 C95,80 94,76 97,73 Z" fill="${CREAM}"/>
        <!-- Pointed Fox Ears -->
        <polygon points="36,44 37,18 53,34" fill="#D9825B" stroke="${INK}" stroke-width="2.4" stroke-linejoin="round"/>
        <polygon points="37,18 42,27 36.5,27" fill="${INK}"/>
        <polygon points="84,44 83,18 67,34" fill="#D9825B" stroke="${INK}" stroke-width="2.4" stroke-linejoin="round"/>
        <polygon points="83,18 78,27 83.5,27" fill="${INK}"/>
        ${cozyOutfitSvg}
        <!-- Rounded Fox Head with Cream Cheeks -->
        <ellipse cx="60" cy="54" rx="26.5" ry="22" fill="#D9825B" stroke="${INK}" stroke-width="2.5"/>
        <path d="M35,58 Q46,52 60,60 Q74,52 85,58 C82,70 72,76 60,76 C48,76 38,70 35,58 Z" fill="${CREAM}"/>
        <ellipse cx="60" cy="54" rx="26.5" ry="22" fill="none" stroke="${INK}" stroke-width="2.5"/>
        ${cheeksSvg}
        ${eyesSvg}
        <g class="p-beak">
          <circle cx="60" cy="58.5" r="2.6" fill="${INK}"/>
          <path d="M56.5,62.5 Q60,65 63.5,62.5" fill="none" stroke="${INK}" stroke-width="1.8" stroke-linecap="round"/>
        </g>
        ${accSvg}
      </svg>`;
  }

  // 3. CAT (Mèo vàng Leo — Hand-Inked Honey Storybook Cat)
  if (petType === "cat") {
    return `
      <svg viewBox="0 0 120 120" width="100%" height="100%" class="mood-${mood}">
        <!-- Curled Tail -->
        <path d="M81,96 Q102,94 99,78" fill="none" stroke="${INK}" stroke-width="6.5" stroke-linecap="round"/>
        <path d="M81,96 Q102,94 99,78" fill="none" stroke="#E8C68A" stroke-width="3.2" stroke-linecap="round"/>
        <!-- Soft Cat Ears -->
        <polygon points="36,44 38,21 53,34" fill="#E8C68A" stroke="${INK}" stroke-width="2.4" stroke-linejoin="round"/>
        <polygon points="40,40 41,28 49,35" fill="#F2BEB3"/>
        <polygon points="84,44 82,21 67,34" fill="#E8C68A" stroke="${INK}" stroke-width="2.4" stroke-linejoin="round"/>
        <polygon points="80,40 79,28 71,35" fill="#F2BEB3"/>
        ${cozyOutfitSvg}
        <!-- Round Honey Cat Head -->
        <ellipse cx="60" cy="54" rx="26.5" ry="22" fill="#E8C68A" stroke="${INK}" stroke-width="2.5"/>
        <!-- Gentle Forehead Stripes -->
        <line x1="56" y1="34" x2="56" y2="39" stroke="#C09352" stroke-width="2.2" stroke-linecap="round"/>
        <line x1="60" y1="33" x2="60" y2="40" stroke="#C09352" stroke-width="2.2" stroke-linecap="round"/>
        <line x1="64" y1="34" x2="64" y2="39" stroke="#C09352" stroke-width="2.2" stroke-linecap="round"/>
        <!-- Delicate Whiskers -->
        <line x1="27" y1="56" x2="36" y2="57" stroke="${INK}" stroke-width="1.6" stroke-linecap="round"/>
        <line x1="27" y1="61" x2="36" y2="60" stroke="${INK}" stroke-width="1.6" stroke-linecap="round"/>
        <line x1="84" y1="57" x2="93" y2="56" stroke="${INK}" stroke-width="1.6" stroke-linecap="round"/>
        <line x1="84" y1="60" x2="93" y2="61" stroke="${INK}" stroke-width="1.6" stroke-linecap="round"/>
        ${cheeksSvg}
        ${eyesSvg}
        <g class="p-beak">
          <path d="M55.5,60 Q57.8,63 60,59.5 Q62.2,63 64.5,60" fill="none" stroke="${INK}" stroke-width="1.9" stroke-linecap="round"/>
        </g>
        ${accSvg}
      </svg>`;
  }

  // 4. OWL (Cú mèo Ollie — Hand-Inked Cocoa Storybook Owl)
  if (petType === "owl") {
    return `
      <svg viewBox="0 0 120 120" width="100%" height="100%" class="mood-${mood}">
        <!-- Cute Little Ear Tufts -->
        <polygon points="36,42 33,24 49,33" fill="#8C7461" stroke="${INK}" stroke-width="2.3" stroke-linejoin="round"/>
        <polygon points="84,42 87,24 71,33" fill="#8C7461" stroke="${INK}" stroke-width="2.3" stroke-linejoin="round"/>
        ${cozyOutfitSvg}
        <!-- Round Owl Head -->
        <ellipse cx="60" cy="54" rx="26.5" ry="22" fill="#9A826F" stroke="${INK}" stroke-width="2.5"/>
        <!-- Cream Owl Facial Discs -->
        <circle cx="48" cy="55" r="11.5" fill="${CREAM}"/>
        <circle cx="72" cy="55" r="11.5" fill="${CREAM}"/>
        <ellipse cx="60" cy="60" rx="14" ry="10" fill="${CREAM}"/>
        ${cheeksSvg}
        ${eyesSvg}
        <g class="p-beak">
          <polygon points="56.5,58 63.5,58 60,64" fill="#E2A45B" stroke="${INK}" stroke-width="1.8" stroke-linejoin="round"/>
        </g>
        ${accSvg}
      </svg>`;
  }

  // 5. PENGUIN (Cánh cụt Pingo — Hand-Inked Slate-Sage Storybook Penguin)
  return `
    <svg viewBox="0 0 120 120" width="100%" height="100%" class="mood-${mood}">
      ${cozyOutfitSvg}
      <!-- Rounded Slate-Blue Head -->
      <ellipse cx="60" cy="54" rx="26.5" ry="22.5" fill="#526D7A" stroke="${INK}" stroke-width="2.5"/>
      <!-- Soft Cream Penguin Face Mask -->
      <path d="M38,56 C38,44 50,42 60,49 C70,42 82,44 82,56 C82,69 73,75.5 60,75.5 C47,75.5 38,69 38,56 Z" fill="${CREAM}"/>
      ${cheeksSvg}
      ${eyesSvg}
      <g class="p-beak">
        <ellipse cx="60" cy="60" rx="5.5" ry="3.6" fill="#E2A45B" stroke="${INK}" stroke-width="1.9"/>
      </g>
      ${accSvg}
    </svg>
  `;
}

// Keep backward-compatible alias
function kwBuildChibiPingoSvg(hatId, mood) {
  return kwBuildPetSvg(kwStats.petType || "rabbit", hatId, mood);
}

const KW_ICONS = {
  home: `<svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round" stroke-linejoin="round"><path d="M3 10.5L12 3l9 7.5"/><path d="M5 9.5V20h14V9.5"/></svg>`,
  book: `<svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round" stroke-linejoin="round"><path d="M4 19.5A2.5 2.5 0 0 1 6.5 17H20"/><path d="M6.5 2H20v20H6.5A2.5 2.5 0 0 1 4 19.5v-15A2.5 2.5 0 0 1 6.5 2z"/></svg>`,
  games: `<svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="6" width="18" height="12" rx="4"/><path d="M8 10v4M6 12h4"/><circle cx="15.5" cy="11" r="1" fill="currentColor"/><circle cx="17.5" cy="13" r="1" fill="currentColor"/></svg>`,
  mic: `<svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round" stroke-linejoin="round"><rect x="9" y="2" width="6" height="11" rx="3"/><path d="M5 10a7 7 0 0 0 14 0"/><line x1="12" y1="19" x2="12" y2="22"/></svg>`,
  scan: `<svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round" stroke-linejoin="round"><path d="M23 19a2 2 0 0 1-2 2H3a2 2 0 0 1-2-2V8a2 2 0 0 1 2-2h4l2-3h6l2 3h4a2 2 0 0 1 2 2z"/><circle cx="12" cy="13" r="4"/></svg>`,
  pet: `<svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="13" r="8"/><circle cx="9.5" cy="11" r="1" fill="currentColor"/><circle cx="14.5" cy="11" r="1" fill="currentColor"/><path d="M10 15c1.2 1 2.8 1 4 0"/></svg>`,
  note: `<svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round" stroke-linejoin="round"><path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z"/><polyline points="14 2 14 8 20 8"/><line x1="8" y1="13" x2="16" y2="13"/><line x1="8" y1="17" x2="13" y2="17"/></svg>`,
  awards: `<svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.1" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="9" r="6"/><path d="M8.5 14L7 21l5-2.5L17 21l-1.5-7"/></svg>`,
  star: `<svg width="15" height="15" viewBox="0 0 24 24" fill="#F59E0B"><path d="M12 2l3.1 6.3 6.9 1-5 4.9 1.2 6.8L12 17.8 5.8 21l1.2-6.8-5-4.9 6.9-1z"/></svg>`,
  fish: `<svg width="15" height="15" viewBox="0 0 24 24" fill="#0EA5E9"><path d="M12 6c4.5 0 8 3 9.5 6-1.5 3-5 6-9.5 6-2.8 0-5.3-1.2-7.2-3L2 17V7l2.8 2C6.7 7.2 9.2 6 12 6z"/></svg>`
};

function kwRefreshSprites() {
  const svg = kwBuildPetSvg(kwStats.petType || "rabbit", kwStats.hat, kwMood);
  document.querySelectorAll(".js-pingo-sprite").forEach(el => { el.innerHTML = svg; });
  const sb = document.getElementById("kwTopCurrencies");
  if (sb) {
    sb.innerHTML = `
      <span class="stat-chip" title="Thức ăn thưởng">${KW_ICONS.fish} ${kwStats.treats}</span>
      <span class="stat-chip" title="Sao tích lũy">${KW_ICONS.star} ${kwStats.stars}</span>
    `;
  }
  const sideStats = document.getElementById("kwSideCurrencies");
  if (sideStats) {
    sideStats.innerHTML = `
      <span class="sidebar-stat-pill" title="Thức ăn thưởng">${KW_ICONS.fish} ${kwStats.treats}</span>
      <span class="sidebar-stat-pill" title="Sao tích lũy">${KW_ICONS.star} ${kwStats.stars}</span>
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
    { id: "HOME", href: "./index.html", ic: KW_ICONS.home, label: "Trang chủ", short: "Trang chủ", mob: true },
    { id: "DICT", href: "./tu-dien.html", ic: KW_ICONS.book, label: "Từ điển 766 từ", short: "Từ điển", mob: true },
    { id: "GAMES", href: "./tro-choi.html", ic: KW_ICONS.games, label: "Trò chơi & Thẻ từ", short: "Trò chơi", mob: true },
    { id: "SPEAK", href: "./luyen-noi.html", ic: KW_ICONS.mic, label: "Luyện nghe & Nói", short: "Nghe nói", mob: false },
    { id: "SCAN", href: "./quet-anh.html", ic: KW_ICONS.scan, label: "Quét hình ảnh", short: "Quét ảnh", mob: true },
    { id: "PET", href: "./linh-thu.html", ic: KW_ICONS.pet, label: "Đổi linh thú", short: "Linh thú", mob: true },
    { id: "NOTES", href: "./ghi-chu.html", ic: KW_ICONS.note, label: "Sổ ghi chú", short: "Ghi chú", mob: false },
    { id: "AWARDS", href: "./thanh-tich.html", ic: KW_ICONS.awards, label: "Tiến độ & Cài đặt", short: "Tiến độ", mob: false }
  ];

  // Desktop Cozy Sage Left Sidebar (Quiet Place Storybook Style)
  const sidebar = document.createElement("aside");
  sidebar.className = "sage-sidebar";
  sidebar.innerHTML = `
    <a class="sidebar-brand" href="./index.html">
      <span class="brand-mark">
        <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><path d="M12 3L5 13h4l-3 6h12l-3-6h4L12 3z"/><path d="M12 19v3"/></svg>
      </span>
      <span class="brand-title">Pingo English</span>
    </a>
    <nav class="sidebar-nav">
      ${pages.map(p => `<a href="${p.href}" class="side-nav-link ${p.id === activePage ? "active" : ""}">${p.ic} <span>${p.label}</span></a>`).join("")}
    </nav>
    <div class="sidebar-stats" id="kwSideCurrencies"></div>
    <div class="sidebar-forest">
      <a href="./linh-thu.html" class="sidebar-forest-pet js-pingo-sprite" title="Đổi linh thú & trò chuyện"></a>
      <svg viewBox="0 0 224 158" width="100%" height="100%" preserveAspectRatio="xMidYMax slice">
        <!-- Soft Distant Pine Trees -->
        <polygon points="154,32 126,96 182,96" fill="#5B7B71"/>
        <polygon points="154,54 120,118 188,118" fill="#4E6D63"/>
        <rect x="150" y="116" width="8" height="22" fill="#5D4C42"/>
        <polygon points="196,54 176,104 216,104" fill="#527268"/>
        <polygon points="196,72 172,122 220,122" fill="#47665C"/>
        <rect x="193" y="120" width="6" height="18" fill="#5D4C42"/>
        <!-- Soft Grassy Meadow Mound -->
        <ellipse cx="112" cy="156" rx="135" ry="34" fill="#89A99B"/>
        <ellipse cx="64" cy="158" rx="88" ry="24" fill="#9BB8AA"/>
        <!-- Cute Little Storybook Mushrooms -->
        <rect x="115" y="131" width="5" height="9" rx="2" fill="#F8F3EA"/>
        <path d="M109,132 C109,123 126,123 126,132 Z" fill="#D97757"/>
        <circle cx="115" cy="128" r="1.4" fill="#FCFBF7"/>
        <circle cx="121" cy="129" r="1.2" fill="#FCFBF7"/>
        <rect x="132" y="135" width="4" height="7" rx="2" fill="#F8F3EA"/>
        <path d="M128,136 C128,129 140,129 140,136 Z" fill="#DF8365"/>
        <!-- Tiny Wildflowers -->
        <circle cx="96" cy="140" r="2.2" fill="#FCFBF7"/>
        <circle cx="164" cy="138" r="2.4" fill="#FCFBF7"/>
      </svg>
    </div>
  `;
  document.body.prepend(sidebar);

  // Mobile Compact Header Bar
  const mobTop = document.createElement("header");
  mobTop.className = "mobile-top-bar";
  mobTop.innerHTML = `
    <a style="text-decoration:none;display:flex;align-items:center;gap:8px;color:#FCFBF7" href="./index.html">
      <span class="brand-mark" style="width:28px;height:28px;font-size:14px">P</span>
      <span class="brand-title" style="font-size:15.5px">Pingo English</span>
    </a>
    <div class="currency-strip" id="kwTopCurrencies"></div>
  `;
  document.body.prepend(mobTop);

  const mobNav = document.createElement("nav");
  mobNav.className = "mobile-bottom-nav";
  mobNav.innerHTML = pages.filter(p => p.mob).map(p => `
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
        kwToggleQuickChat();
      }
    });

    const drawer = document.createElement("div");
    drawer.id = "kwQuickChatDrawer";
    drawer.className = "quick-chat-drawer";
    drawer.innerHTML = `
      <div class="quick-chat-head">
        <div style="display:flex;align-items:center;gap:8px">
          <div style="width:30px;height:30px" class="js-pingo-sprite"></div>
          <div>
            <div id="kwQuickChatTitle" style="font-size:13px;font-weight:800;color:var(--text)">Hỏi đáp cùng linh thú</div>
            <div style="font-size:11px;color:var(--muted)">Hỏi gì đáp nấy: từ vựng, dịch câu, toán, khoa học...</div>
          </div>
        </div>
        <button class="btn btn-outline" style="padding:3px 9px;font-size:12px" onclick="kwToggleQuickChat(false)">Đóng</button>
      </div>
      <div class="quick-chat-body" id="kwQuickChatBody"></div>
      <div style="display:flex;gap:5px;overflow-x:auto;padding:6px 10px;border-top:1px solid var(--border);background:#F8FAFC">
        <button class="filter-pill" style="padding:3px 8px;font-size:11px" onclick="kwSendQuickPreset('Gợi ý bài đang học')">Gợi ý bài</button>
        <button class="filter-pill" style="padding:3px 8px;font-size:11px" onclick="kwSendQuickPreset('Con voi tiếng Anh là gì?')">Con voi?</button>
        <button class="filter-pill" style="padding:3px 8px;font-size:11px" onclick="kwSendQuickPreset('Sao Hỏa là gì?')">Sao Hỏa?</button>
        <button class="filter-pill" style="padding:3px 8px;font-size:11px" onclick="kwSendQuickPreset('Đố vui tiếng Anh')">Đố vui</button>
      </div>
      <div class="quick-chat-foot">
        <input id="kwQuickChatInp" onkeydown="if(event.key==='Enter')kwSendQuickChat()" placeholder="Hỏi bất cứ điều gì..." style="flex:1;border:1.5px solid var(--border-strong);border-radius:10px;padding:7px 10px;font-size:12.5px;outline:none" />
        <button class="btn btn-blue" style="padding:7px 12px;font-size:12.5px" onclick="kwSendQuickChat()">Gửi</button>
      </div>
    `;
    document.body.appendChild(drawer);
    kwInitQuickChat();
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

// ============================================================================
// UNIVERSAL "HỎI GÌ ĐÁP NẤY" COMPANION BRAIN (Zero-Key Hybrid AI + Optional Gemini)
// Understands accented & unaccented Vietnamese, chat shorthand (bn, j, ko, dc, ntn),
// English/Vietnamese translation, 150k-word IPA dictionary, grammar, math,
// world knowledge (Wikipedia + science/geography), bilingual stories, and riddles.
// ============================================================================

window.kwCompanionState = {
  lastWord: null,
  pendingRiddle: null,
  storyIdx: 0,
  riddleIdx: 0,
  jokeIdx: 0
};

function kwEscHtml(s) {
  return String(s || "")
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;");
}

window.kwFormatChatHtml = (text, speakEn) => {
  let html = kwEscHtml(text)
    .replace(/\*\*(.+?)\*\*/g, "<b>$1</b>")
    .replace(/\n/g, "<br/>");
  if (speakEn) {
    const safeSpeak = String(speakEn).replace(/\\/g, "").replace(/'/g, "\\'").replace(/"/g, "");
    html += `<div><button class="chat-speak-chip" onclick="kwSpeak('${safeSpeak}', 0.86)">🔊 Nghe phát âm</button></div>`;
  }
  return html;
};

function kwFold(s) {
  return String(s || "")
    .normalize("NFD")
    .replace(/[\u0300-\u036f]/g, "")
    .replace(/đ/g, "d")
    .replace(/Đ/g, "D")
    .toLowerCase()
    .trim();
}

function kwExpandShorthand(raw) {
  let s = " " + String(raw || "").trim() + " ";
  const rules = [
    [/\bbn\b/gi, "bạn"],
    [/\bb\b(?=\s+(?:la|ten|biet|co|oi|khoe))/gi, "bạn"],
    [/\bj\b/gi, "gì"],
    [/\bgi\b/gi, "gì"],
    [/\b(?:ko|khong|hong|hok|k)\b/gi, "không"],
    [/\b(?:dc|đc|duoc)\b/gi, "được"],
    [/\b(?:mk|mik)\b/gi, "mình"],
    [/\bvs\b/gi, "với"],
    [/\bntn\b/gi, "như thế nào"],
    [/\btieng\s+anh\b/gi, "tiếng Anh"],
    [/\btieng\s+viet\b/gi, "tiếng Việt"],
    [/\bnghia\s+la\b/gi, "nghĩa là"],
    [/\bphat\s+am\b/gi, "phát âm"],
    [/\bbang\s+may\b/gi, "bằng mấy"],
    [/\bbao\s+nhieu\b/gi, "bao nhiêu"],
    [/\btai\s+sao\b/gi, "tại sao"],
    [/\bvi\s+sao\b/gi, "vì sao"],
    [/\bo\s+dau\b/gi, "ở đâu"],
    [/\bla\s+ai\b/gi, "là ai"],
    [/\bke\s+chuyen\b/gi, "kể chuyện"],
    [/\bdo\s+vui\b/gi, "đố vui"],
    [/\bthu\s+do\b/gi, "thủ đô"]
  ];
  for (const [re, rep] of rules) s = s.replace(re, rep);
  return s.trim();
}

async function kwFetchJsonTimeout(url, options = {}, ms = 5500) {
  const ctrl = new AbortController();
  const timer = setTimeout(() => ctrl.abort(), ms);
  try {
    const res = await fetch(url, { ...options, signal: ctrl.signal });
    if (!res.ok) return null;
    return await res.json();
  } catch {
    return null;
  } finally {
    clearTimeout(timer);
  }
}

async function kwTranslateGtx(text, sl = "auto", tl = "en") {
  const q = String(text || "").trim();
  if (!q) return null;
  const u = `https://translate.googleapis.com/translate_a/single?client=gtx&sl=${sl}&tl=${tl}&dt=t&q=${encodeURIComponent(q)}`;
  const d = await kwFetchJsonTimeout(u, {}, 5000);
  if (Array.isArray(d) && Array.isArray(d[0])) {
    const translated = d[0].map(seg => (seg && seg[0]) || "").join("").trim();
    const detectedLang = d[2] || sl;
    if (translated) return { text: translated, lang: detectedLang };
  }
  // Backup: MyMemory
  const pair = `${sl === "auto" ? "vi" : sl}|${tl}`;
  const mm = await kwFetchJsonTimeout(`https://api.mymemory.translated.net/get?q=${encodeURIComponent(q)}&langpair=${pair}`, {}, 5000);
  const mmTxt = mm?.responseData?.translatedText;
  if (mmTxt) return { text: mmTxt.trim(), lang: sl };
  return null;
}

async function kwFetchDictEntry(enWord) {
  const clean = String(enWord || "").toLowerCase().replace(/^(?:a|an|the|to)\s+/i, "").replace(/[^a-z\- ]/g, "").trim();
  if (!clean || clean.split(/\s+/).length > 2) return null;
  const d = await kwFetchJsonTimeout(`https://api.dictionaryapi.dev/api/v2/entries/en/${encodeURIComponent(clean)}`, {}, 4500);
  if (!Array.isArray(d) || !d[0]) return null;
  const entry = d[0];
  let ipa = entry.phonetic || "";
  if (!ipa && Array.isArray(entry.phonetics)) {
    const p = entry.phonetics.find(x => x && x.text);
    if (p) ipa = p.text;
  }
  let pos = "", defEn = "", exEn = "", syns = [], ants = [];
  if (Array.isArray(entry.meanings)) {
    for (const m of entry.meanings) {
      if (!pos && m.partOfSpeech) pos = m.partOfSpeech;
      if (Array.isArray(m.synonyms)) syns.push(...m.synonyms);
      if (Array.isArray(m.antonyms)) ants.push(...m.antonyms);
      if (Array.isArray(m.definitions)) {
        for (const df of m.definitions) {
          if (!defEn && df.definition) defEn = df.definition;
          if (!exEn && df.example) exEn = df.example;
        }
      }
    }
  }
  return {
    word: (entry.word || clean).toUpperCase(),
    ipa: ipa || `/${clean}/`,
    pos,
    defEn,
    exEn,
    synonyms: [...new Set(syns)].slice(0, 5),
    antonyms: [...new Set(ants)].slice(0, 5)
  };
}

async function kwSearchWikipedia(topicVi) {
  const q = String(topicVi || "").trim();
  if (!q) return null;
  const viUrl = `https://vi.wikipedia.org/w/api.php?action=query&format=json&origin=*&prop=extracts&exintro=1&explaintext=1&exsentences=2&generator=search&gsrsearch=${encodeURIComponent(q)}&gsrlimit=1`;
  const viData = await kwFetchJsonTimeout(viUrl, {}, 5000);
  const pages = viData?.query?.pages;
  if (pages) {
    const first = Object.values(pages)[0];
    if (first && first.extract && first.extract.trim().length > 25) {
      return { title: first.title, summary: first.extract.trim().replace(/\s+/g, " ") };
    }
  }
  // Fallback: English Wikipedia -> Vietnamese translation
  const enTr = await kwTranslateGtx(q, "auto", "en");
  if (enTr && enTr.text) {
    const enUrl = `https://en.wikipedia.org/w/api.php?action=query&format=json&origin=*&prop=extracts&exintro=1&explaintext=1&exsentences=2&generator=search&gsrsearch=${encodeURIComponent(enTr.text)}&gsrlimit=1`;
    const enData = await kwFetchJsonTimeout(enUrl, {}, 5000);
    const enPages = enData?.query?.pages;
    if (enPages) {
      const firstEn = Object.values(enPages)[0];
      if (firstEn && firstEn.extract) {
        const viSum = await kwTranslateGtx(firstEn.extract.trim(), "en", "vi");
        if (viSum && viSum.text) return { title: firstEn.title, summary: viSum.text, enTitle: firstEn.title };
      }
    }
  }
  return null;
}

function kwNumToEnglish(n) {
  if (!Number.isFinite(n)) return String(n);
  if (n === 0) return "zero";
  if (n < 0) return "minus " + kwNumToEnglish(Math.abs(n));
  if (!Number.isInteger(n)) {
    const [ip, dp] = String(Number(n.toFixed(2))).split(".");
    const decWords = (dp || "").split("").map(d => ["zero","one","two","three","four","five","six","seven","eight","nine"][Number(d)]).join(" ");
    return kwNumToEnglish(Number(ip)) + (decWords ? " point " + decWords : "");
  }
  const ones = ["","one","two","three","four","five","six","seven","eight","nine","ten","eleven","twelve","thirteen","fourteen","fifteen","sixteen","seventeen","eighteen","nineteen"];
  const tens = ["","","twenty","thirty","forty","fifty","sixty","seventy","eighty","ninety"];
  function under1000(x) {
    if (x < 20) return ones[x];
    if (x < 100) return tens[Math.floor(x / 10)] + (x % 10 ? "-" + ones[x % 10] : "");
    return ones[Math.floor(x / 100)] + " hundred" + (x % 100 ? " " + under1000(x % 100) : "");
  }
  if (n < 1000) return under1000(n);
  if (n < 1000000) return under1000(Math.floor(n / 1000)) + " thousand" + (n % 1000 ? " " + under1000(n % 1000) : "");
  if (n < 1000000000) return under1000(Math.floor(n / 1000000)) + " million" + (n % 1000000 ? " " + kwNumToEnglish(n % 1000000) : "");
  return String(n);
}

function kwTrySolveMath(raw, folded) {
  // Square root
  const sqrtM = folded.match(/(?:can bac hai cua|can cua|sqrt)\s*\(?\s*(\d+(?:\.\d+)?)\s*\)?/);
  if (sqrtM) {
    const v = Number(sqrtM[1]), ans = Number(Math.sqrt(v).toFixed(4));
    const enAns = kwNumToEnglish(ans);
    return {
      text: `Căn bậc hai của **${v}** là **${ans}**.\nTiếng Anh đọc kết quả là: **"${enAns}"** (The square root of ${v} is ${ans}).`,
      speakEn: `The square root of ${v} is ${enAns}`
    };
  }
  // Percentage: X% của Y
  const pctM = folded.match(/(\d+(?:\.\d+)?)\s*%\s*(?:cua|of)\s*(\d+(?:\.\d+)?)/);
  if (pctM) {
    const p = Number(pctM[1]), total = Number(pctM[2]);
    const ans = Number(((p * total) / 100).toFixed(2));
    return {
      text: `**${p}%** của **${total}** bằng **${ans}**.\nTiếng Anh: **"${p} percent of ${total} is ${kwNumToEnglish(ans)}."**`,
      speakEn: `${p} percent of ${total} is ${kwNumToEnglish(ans)}`
    };
  }
  // Arithmetic expression
  let expr = folded
    .replace(/,/g, ".")
    .replace(/(\d)\s*(?:cong|plus)\s*(\d)/g, "$1 + $2")
    .replace(/(\d)\s*(?:tru|minus)\s*(\d)/g, "$1 - $2")
    .replace(/(\d)\s*(?:nhan|x|×|times)\s*(\d)/g, "$1 * $2")
    .replace(/(\d)\s*(?:chia|÷|:|divided by)\s*(\d)/g, "$1 / $2")
    .replace(/(\d)\s*(?:mu|\^)\s*(\d)/g, "$1 ** $2");

  const mathMatch = expr.match(/(\(?\d+(?:\.\d+)?\)?(?:\s*(?:\*\*|[+\-*/])\s*\(?\d+(?:\.\d+)?\)?)+)/);
  if (mathMatch) {
    const candidate = mathMatch[1].trim();
    if (/^[0-9+\-*/().\s]+$/.test(candidate)) {
      try {
        const val = Function('"use strict"; return (' + candidate + ')')();
        if (typeof val === "number" && Number.isFinite(val)) {
          const cleanVal = Number.isInteger(val) ? val : Number(val.toFixed(3));
          const displayExpr = candidate.replace(/\*\*/g, "^").replace(/\*/g, "×").replace(/\//g, "÷");
          const enWords = kwNumToEnglish(cleanVal);
          return {
            text: `Kết quả phép tính: **${displayExpr} = ${cleanVal}**.\nTrong tiếng Anh, số **${cleanVal}** đọc là **"${enWords}"**.`,
            speakEn: String(enWords)
          };
        }
      } catch {}
    }
  }
  return null;
}

const KW_STORIES = [
  {
    title: "The Tortoise and the Hare (Rùa và Thỏ)",
    en: "Once upon a time, a fast hare laughed at a slow tortoise. During the race, the hare fell asleep, while the tortoise kept walking step by step and won the race!",
    vi: "Ngày xưa, một chú thỏ chạy nhanh chê chú rùa chậm chạp. Trong cuộc đua, thỏ chủ quan ngủ quên, còn rùa kiên trì bước từng bước và giành chiến thắng. Bài học: **Slow and steady wins the race** (Chậm mà chắc sẽ thành công)."
  },
  {
    title: "The Lion and the Mouse (Sư tử và Chuột nhắt)",
    en: "A big lion spared a tiny mouse. Later, when the lion was trapped in a hunter's net, the little mouse chewed the ropes and set the lion free.",
    vi: "Chú sư tử lớn tha mạng cho chú chuột nhỏ. Sau này khi sư tử mắc lưới thợ săn, chính chuột nhỏ đã cắn đứt dây cứu sư tử. Bài học: **No act of kindness is ever wasted** (Lòng tốt không bao giờ uổng phí)."
  },
  {
    title: "The Clever Crow (Chú quạ thông minh)",
    en: "A thirsty crow found a pitcher with very little water. It dropped small pebbles into the pitcher one by one until the water rose high enough to drink!",
    vi: "Một chú quạ khát nước tìm thấy bình có ít nước ở đáy. Quạ gắp từng viên sỏi nhỏ thả vào bình cho nước dâng lên rồi uống. Bài học: **Where there is a will, there is a way** (Có chí thì nên)."
  },
  {
    title: "The Boy Who Cried Wolf (Cậu bé chăn cừu)",
    en: "A shepherd boy shouted 'Wolf!' twice as a joke to trick the villagers. When a real wolf came, nobody believed him anymore.",
    vi: "Cậu bé chăn cừu hai lần hét 'Có sói!' để trêu dân làng. Đến khi sói thật xuất hiện thì không ai còn tin nữa. Bài học: **Always tell the truth** (Hãy luôn trung thực)."
  }
];

const KW_RIDDLES = [
  { q: "Đố bạn: Con vật nào có cái vòi rất dài và đôi tai to? (Hãy trả lời bằng tiếng Anh nhé!)", ans: ["elephant", "con voi", "voi"], word: "ELEPHANT", vi: "Con voi", ipa: "/ˈɛl.ɪ.fənt/" },
  { q: "Đố bạn: Quả gì dài, khi chín có vỏ màu vàng và các chú khỉ rất thích ăn? (Gõ tên tiếng Anh nhé!)", ans: ["banana", "qua chuoi", "chuoi"], word: "BANANA", vi: "Quả chuối", ipa: "/bəˈnɑː.nə/" },
  { q: "Đố bạn: What has hands and a face, but cannot clap? (Đồ vật gì có kim/tay và mặt số nhưng không vỗ tay được?)", ans: ["clock", "watch", "dong ho"], word: "CLOCK", vi: "Chiếc đồng hồ", ipa: "/klɒk/" },
  { q: "Đố bạn: Con vật nào có cái cổ cao nhất thế giới để ăn lá trên ngọn cây? (Thử trả lời bằng tiếng Anh nào!)", ans: ["giraffe", "huou cao co"], word: "GIRAFFE", vi: "Hươu cao cổ", ipa: "/dʒɪˈrɑːf/" },
  { q: "Đố bạn: Cái gì xuất hiện trên bầu trời với 7 sắc màu rực rỡ sau cơn mưa?", ans: ["rainbow", "cau vong"], word: "RAINBOW", vi: "Cầu vồng", ipa: "/ˈreɪn.bəʊ/" },
  { q: "Đố bạn: Đồ vật gì dùng để che nắng và che mưa khi đi ra ngoài? (Tiếng Anh bắt đầu bằng chữ U)", ans: ["umbrella", "cai o", "cai du"], word: "UMBRELLA", vi: "Cái ô (dù)", ipa: "/ʌmˈbrel.ə/" }
];

const KW_JOKES = [
  { text: "**Câu chuyện vui song ngữ:**\n— Why is the letter **B** always cool? (Tại sao chữ B luôn mát mẻ?)\n— Because it sits right next to **AC**! (Vì trong bảng chữ cái A-B-C, chữ B ngồi ngay cạnh máy điều hòa AC!)", speak: "Why is the letter B always cool? Because it sits right next to A C!" },
  { text: "**Câu chuyện vui song ngữ:**\n— What kind of tree fits in your hand? (Cây gì nằm gọn trong lòng bàn tay?)\n— A **palm tree**! (**Palm** vừa có nghĩa là cây cọ, vừa có nghĩa là lòng bàn tay!)", speak: "What kind of tree fits in your hand? A palm tree!" },
  { text: "**Câu chuyện vui song ngữ:**\n— Why was the math book sad? (Tại sao quyển sách Toán lại buồn?)\n— Because it had too many **problems**! (**Problem** vừa là bài toán, vừa là rắc rối!)", speak: "Why was the math book sad? Because it had too many problems!" }
];

const KW_GRAMMAR_KB = [
  {
    match: /hien tai don|present simple/,
    text: "**Thì Hiện tại đơn (Present Simple):** diễn tả thói quen hoặc sự thật hiển nhiên.\n• Công thức: **I/You/We/They + V** | **He/She/It + V(s/es)**.\n• Phủ định / Câu hỏi: dùng **don't / doesn't** và **Do / Does**.\n• Ví dụ: **She walks to school every day.** (Cô ấy đi bộ tới trường mỗi ngày.)",
    speak: "She walks to school every day."
  },
  {
    match: /hien tai tiep dien|present continuous/,
    text: "**Thì Hiện tại tiếp diễn (Present Continuous):** diễn tả việc đang xảy ra ngay lúc nói.\n• Công thức: **S + am / is / are + V-ing**.\n• Dấu hiệu: *now, right now, at the moment, Look!*.\n• Ví dụ: **I am learning English right now.** (Mình đang học tiếng Anh ngay bây giờ.)",
    speak: "I am learning English right now."
  },
  {
    match: /qua khu don|past simple/,
    text: "**Thì Quá khứ đơn (Past Simple):** diễn tả hành động đã xảy ra và kết thúc trong quá khứ.\n• Công thức: **S + V-ed / V2 (bất quy tắc)**; phủ định dùng **didn't + V**.\n• Dấu hiệu: *yesterday, last week, ago*.\n• Ví dụ: **We visited the zoo yesterday.** (Hôm qua chúng mình đã đi sở thú.)",
    speak: "We visited the zoo yesterday."
  },
  {
    match: /tuong lai don|future simple|\bwill\b.*ngu phap/,
    text: "**Thì Tương lai đơn (Future Simple):** diễn tả dự định hoặc dự đoán trong tương lai.\n• Công thức: **S + will + V (nguyên mẫu)**.\n• Ví dụ: **Tomorrow I will read a new book.** (Ngày mai mình sẽ đọc một cuốn sách mới.)",
    speak: "Tomorrow I will read a new book."
  },
  {
    match: /dung a va an|phan biet a va an|mao tu|\ba\s+an\s+the\b/,
    text: "**Cách dùng mạo từ A / AN / THE:**\n• **AN** đứng trước từ bắt đầu bằng **âm nguyên âm** (u, e, o, a, i) — ví dụ: *an apple, an orange, an umbrella, an hour*.\n• **A** đứng trước từ bắt đầu bằng **âm phụ âm** — ví dụ: *a cat, a book, a university*.\n• **THE** dùng cho sự vật đã xác định hoặc duy nhất (*the sun, the moon*).",
    speak: "An apple, an orange, a cat, the sun."
  },
  {
    match: /\bin\s+on\s+at\b|gioi tu in on at/,
    text: "**Mẹo nhớ giới từ IN / ON / AT (IN năm - ON ngày - AT giờ):**\n• **IN**: tháng, năm, mùa, buổi (*in May, in 2026, in the morning*) hoặc không gian bên trong (*in the box*).\n• **ON**: thứ, ngày cụ thể (*on Monday, on May 5th*) hoặc trên bề mặt (*on the table*).\n• **AT**: giờ giấc, địa điểm cụ thể (*at 7 o'clock, at school*).",
    speak: "In the morning, on Monday, at seven o'clock."
  },
  {
    match: /am is are|dong tu to be/,
    text: "**Cách chia động từ TO BE (am / is / are):**\n• **I + am** (*I am a student.*)\n• **He / She / It / Danh từ số ít + is** (*She is happy. The cat is cute.*)\n• **You / We / They / Danh từ số nhiều + are** (*They are good friends.*)",
    speak: "I am a student. She is happy. They are good friends."
  },
  {
    match: /danh tu so nhieu|them s hay es|so it so nhieu/,
    text: "**Quy tắc chuyển danh từ sang số nhiều:**\n• Thông thường thêm **-s**: *cat → cats, book → books*.\n• Tận cùng là *s, sh, ch, x, z, o* thêm **-es**: *box → boxes, bus → buses, watch → watches*.\n• Bất quy tắc cần nhớ: *child → children, tooth → teeth, foot → feet, mouse → mice, sheep → sheep*.",
    speak: "One child, two children. One mouse, two mice."
  },
  {
    match: /so sanh hon|so sanh nhat/,
    text: "**So sánh hơn & So sánh nhất:**\n• Tính từ ngắn: thêm **-er** (hơn) và **the ...-est** (nhất) → *tall → taller → the tallest*.\n• Tính từ dài: dùng **more + adj** và **the most + adj** → *beautiful → more beautiful → the most beautiful*.\n• Đặc biệt: *good → better → the best*.",
    speak: "An elephant is bigger than a cat."
  },
  {
    match: /bang chu cai|alphabet|26 chu cai/,
    text: "**Bảng chữ cái tiếng Anh (26 chữ cái):**\n**A B C D E F G — H I J K L M N O P — Q R S T U V — W X Y Z**.\nTrong đó có **5 chữ nguyên âm** là **A, E, I, O, U** và 21 chữ phụ âm.",
    speak: "A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z"
  },
  {
    match: /cac thu trong tuan|7 ngay trong tuan|days of the week/,
    text: "**7 ngày trong tuần bằng tiếng Anh:**\n• Thứ Hai: **Monday** | Thứ Ba: **Tuesday** | Thứ Tư: **Wednesday**\n• Thứ Năm: **Thursday** | Thứ Sáu: **Friday**\n• Thứ Bảy: **Saturday** | Chủ Nhật: **Sunday**.",
    speak: "Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday"
  },
  {
    match: /12 thang|cac thang trong nam|months of the year/,
    text: "**12 tháng trong năm bằng tiếng Anh:**\n1. **January** • 2. **February** • 3. **March** • 4. **April** • 5. **May** • 6. **June**\n7. **July** • 8. **August** • 9. **September** • 10. **October** • 11. **November** • 12. **December**.",
    speak: "January, February, March, April, May, June, July, August, September, October, November, December"
  }
];

const KW_TOPIC_PACKS = {
  space: { keys: ["vu tru", "hanh tinh", "khong gian", "space", "thien van"], title: "Vũ trụ & Hành tinh", words: "1. **EARTH** (/ɜːθ/) — Trái Đất\n2. **MOON** (/muːn/) — Mặt Trăng\n3. **SUN** (/sʌn/) — Mặt Trời\n4. **STAR** (/stɑːr/) — Ngôi sao\n5. **ASTRONAUT** (/ˈæs.trə.nɔːt/) — Phi hành gia\n6. **ROCKET** (/ˈrɒk.ɪt/) — Tên lửa", speak: "Earth, Moon, Sun, Star, Astronaut, Rocket" },
  sea: { keys: ["bien", "dai duong", "hai duong", "ca", "duoi nuoc", "ocean"], title: "Sinh vật biển", words: "1. **DOLPHIN** (/ˈdɒl.fɪn/) — Cá heo\n2. **WHALE** (/weɪl/) — Cá voi\n3. **SHARK** (/ʃɑːk/) — Cá mập\n4. **OCTOPUS** (/ˈɒk.tə.pəs/) — Bạch tuộc\n5. **TURTLE** (/ˈtɜː.təl/) — Rùa biển\n6. **CRAB** (/kræb/) — Con cua", speak: "Dolphin, Whale, Shark, Octopus, Turtle, Crab" },
  weather: { keys: ["thoi tiet", "mua nang", "khi hau", "weather"], title: "Thời tiết", words: "1. **SUNNY** (/ˈsʌn.i/) — Trời nắng\n2. **RAINY** (/ˈreɪ.ni/) — Trời mưa\n3. **CLOUDY** (/ˈklaʊ.di/) — Nhiều mây\n4. **WINDY** (/ˈwɪn.di/) — Nhiều gió\n5. **SNOWY** (/ˈsnəʊ.i/) — Có tuyết\n6. **RAINBOW** (/ˈreɪn.bəʊ/) — Cầu vồng", speak: "Sunny, Rainy, Cloudy, Windy, Snowy, Rainbow" },
  jobs: { keys: ["nghe nghiep", "cong viec", "job", "bac si", "giao vien"], title: "Nghề nghiệp", words: "1. **TEACHER** (/ˈtiː.tʃər/) — Giáo viên\n2. **DOCTOR** (/ˈdɒk.tər/) — Bác sĩ\n3. **PILOT** (/ˈpaɪ.lət/) — Phi công\n4. **CHEF** (/ʃef/) — Đầu bếp\n5. **FIREFIGHTER** (/ˈfaɪəˌfaɪ.tər/) — Lính cứu hỏa\n6. **ARTIST** (/ˈɑː.tɪst/) — Họa sĩ", speak: "Teacher, Doctor, Pilot, Chef, Firefighter, Artist" },
  sports: { keys: ["the thao", "bong da", "sport"], title: "Thể thao", words: "1. **FOOTBALL** (/ˈfʊt.bɔːl/) — Bóng đá\n2. **SWIMMING** (/ˈswɪm.ɪŋ/) — Bơi lội\n3. **BADMINTON** (/ˈbæd.mɪn.tən/) — Cầu lông\n4. **BASKETBALL** (/ˈbɑː.skɪt.bɔːl/) — Bóng rổ\n5. **CYCLING** (/ˈsaɪ.klɪŋ/) — Đạp xe", speak: "Football, Swimming, Badminton, Basketball, Cycling" },
  food: { keys: ["do an", "mon an", "am thuc", "thuc an", "food"], title: "Đồ ăn & Thức uống", words: "1. **RICE** (/raɪs/) — Cơm\n2. **BREAD** (/bred/) — Bánh mì\n3. **NOODLES** (/ˈnuː.dəlz/) — Mì / Phở\n4. **MILK** (/mɪlk/) — Sữa\n5. **CHICKEN** (/ˈtʃɪk.ɪn/) — Thịt gà\n6. **ICE CREAM** (/ˈaɪs ˌkriːm/) — Kem", speak: "Rice, Bread, Noodles, Milk, Chicken, Ice cream" },
  school: { keys: ["truong hoc", "lop hoc", "dung cu hoc tap", "school"], title: "Trường học", words: "1. **CLASSROOM** (/ˈklɑːs.ruːm/) — Lớp học\n2. **BOOK** (/bʊk/) — Quyển sách\n3. **NOTEBOOK** (/ˈnəʊt.bʊk/) — Quyển vở\n4. **BACKPACK** (/ˈbæk.pæk/) — Cặp sách\n5. **RULER** (/ˈruː.lər/) — Thước kẻ\n6. **ERASER** (/ɪˈreɪ.zər/) — Cục tẩy", speak: "Classroom, Book, Notebook, Backpack, Ruler, Eraser" }
};

const KW_SCIENCE_KB = [
  { match: /tai sao bau troi.*xanh|bau troi mau xanh/, text: "Bầu trời có màu xanh vì ánh sáng Mặt Trời gồm nhiều màu sắc; khi đi qua khí quyển Trái Đất, các phân tử không khí **tán xạ ánh sáng màu xanh lam** mạnh hơn các màu khác về mọi hướng.\n• Từ vựng tiếng Anh: **BLUE SKY** (/bluː skaɪ/) — Bầu trời xanh.", speak: "The blue sky is beautiful." },
  { match: /tai sao co mua|mua tu dau/, text: "Mưa hình thành khi nước từ sông, biển bốc hơi lên cao gặp lạnh ngưng tụ thành **đám mây (cloud)**. Khi các giọt nước trong mây tích tụ đủ nặng, chúng rơi xuống tạo thành **mưa (rain)**.", speak: "Clouds make rain." },
  { match: /cau vong.*may mau|tai sao co cau vong/, text: "**Cầu vồng (RAINBOW /ˈreɪn.bəʊ/)** có **7 màu chính** khi ánh sáng Mặt Trời khúc xạ qua các giọt nước mưa: Đỏ (**Red**), Cam (**Orange**), Vàng (**Yellow**), Lục (**Green**), Lam (**Blue**), Chàm (**Indigo**) và Tím (**Violet**).", speak: "Red, orange, yellow, green, blue, indigo, violet." },
  { match: /tai sao la cay.*xanh|chat diep luc/, text: "Lá cây có màu xanh lục vì bên trong lá chứa nhiều **chất diệp lục (chlorophyll)** giúp cây hấp thụ ánh sáng Mặt Trời để quang hợp tạo năng lượng.\n• Từ vựng: **GREEN LEAF** (/ɡriːn liːf/) — Chiếc lá xanh.", speak: "Green leaf" },
  { match: /tai sao ca tho.*duoi nuoc|ca tho bang gi/, text: "Cá thở được dưới nước nhờ **mang cá (gills)**. Khi nước chảy qua mang, các mạch máu nhỏ trong mang hấp thụ khí oxy hòa tan trong nước.\n• Từ vựng: **FISH** (/fɪʃ/) — Con cá.", speak: "Fish breathe underwater with gills." },
  { match: /tai sao co ngay va dem/, text: "Có ngày và đêm vì **Trái Đất (Earth)** tự quay quanh trục của mình một vòng mất khoảng **24 giờ**. Nửa hướng về Mặt Trời là ban ngày (**day**), nửa khuất bóng là ban đêm (**night**).", speak: "Day and night on Earth." },
  { match: /he mat troi.*may hanh tinh|8 hanh tinh/, text: "Hệ Mặt Trời (**Solar System**) có **8 hành tinh** theo thứ tự từ gần Mặt Trời nhất: Sao Thủy (**Mercury**), Sao Kim (**Venus**), Trái Đất (**Earth**), Sao Hỏa (**Mars**), Sao Mộc (**Jupiter**), Sao Thổ (**Saturn**), Sao Thiên Vương (**Uranus**) và Sao Hải Vương (**Neptune**).", speak: "Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune." },
  { match: /dong vat.*lon nhat|con vat.*to nhat/, text: "Động vật lớn nhất trên Trái Đất hiện nay là **Cá voi xanh (BLUE WHALE /bluː weɪl/)**, có thể dài tới 30 mét và nặng hơn 150 tấn!", speak: "Blue whale" },
  { match: /dong vat.*nhanh nhat|con vat.*chay nhanh nhat/, text: "Động vật chạy nhanh nhất trên cạn là **Báo săn (CHEETAH /ˈtʃiː.tə/)**, có thể đạt vận tốc khoảng 100–110 km/giờ!", speak: "Cheetah" },
  { match: /dong vat.*cao nhat|con vat.*cao nhat/, text: "Động vật cao nhất trên cạn là **Hươu cao cổ (GIRAFFE /dʒɪˈrɑːf/)**, cao trung bình từ 4,5 đến gần 6 mét!", speak: "Giraffe" },
  { match: /1 nam co bao nhieu ngay|mot nam.*may ngay/, text: "Một năm thông thường có **365 ngày** (**365 days in a year**), còn năm nhuận (4 năm một lần) có **366 ngày** (tháng 2 có 29 ngày).", speak: "There are three hundred sixty-five days in a year." },
  { match: /nuoc soi.*bao nhieu do/, text: "Ở áp suất tiêu chuẩn, nước tinh khiết sôi ở **100°C** (**Water boils at 100 degrees Celsius**) và đóng băng ở **0°C**.", speak: "Water boils at one hundred degrees Celsius." },
  { match: /ai phat minh.*bong den/, text: "**Thomas Edison** là nhà phát minh nổi tiếng đã hoàn thiện và thương mại hóa bóng đèn sợi đốt (**light bulb** /laɪt bʌlb/) bền bỉ vào năm 1879.", speak: "Light bulb" }
];

const KW_CAPITALS = [
  { keys: ["viet nam", "vietnam"], country: "Việt Nam", en: "Vietnam", cap: "Hà Nội (Hanoi)" },
  { keys: ["nhat ban", "nhat", "japan"], country: "Nhật Bản", en: "Japan", cap: "Tokyo" },
  { keys: ["han quoc", "korea"], country: "Hàn Quốc", en: "South Korea", cap: "Seoul" },
  { keys: ["phap", "france"], country: "Pháp", en: "France", cap: "Paris" },
  { keys: ["anh", "united kingdom", "england"], country: "Vương quốc Anh", en: "the United Kingdom", cap: "London" },
  { keys: ["my", "hoa ky", "usa", "america"], country: "Hoa Kỳ (Mỹ)", en: "the United States", cap: "Washington, D.C." },
  { keys: ["trung quoc", "china"], country: "Trung Quốc", en: "China", cap: "Bắc Kinh (Beijing)" },
  { keys: ["thai lan", "thailand"], country: "Thái Lan", en: "Thailand", cap: "Bangkok" },
  { keys: ["singapore"], country: "Singapore", en: "Singapore", cap: "Singapore" },
  { keys: ["uc", "australia"], country: "Úc", en: "Australia", cap: "Canberra" },
  { keys: ["duc", "germany"], country: "Đức", en: "Germany", cap: "Berlin" },
  { keys: ["y", "italia", "italy"], country: "Ý", en: "Italy", cap: "Rome" },
  { keys: ["nga", "russia"], country: "Nga", en: "Russia", cap: "Moskva (Moscow)" },
  { keys: ["canada"], country: "Canada", en: "Canada", cap: "Ottawa" },
  { keys: ["an do", "india"], country: "Ấn Độ", en: "India", cap: "New Delhi" }
];

window.kwAskCompanion = async function(rawQuery, chatHistory = []) {
  const pet = kwGetCurrentPet();
  const expanded = kwExpandShorthand(rawQuery);
  const folded = kwFold(expanded);

  // 0. Optional Parent-Configured Gemini 2.0 Flash Key
  let geminiKey = "";
  try { geminiKey = localStorage.getItem("pingo_gemini_key") || ""; } catch {}
  if (geminiKey) {
    try {
      const recentTurns = chatHistory.slice(-6).map(m => `${m.who === "kid" ? "Học sinh" : pet.name}: ${m.text}`).join("\n");
      const prompt = `Bạn là ${pet.name} (${pet.desc}), bạn đồng hành thông minh, thân thiện của học sinh Việt Nam tên ${kwStats.kidName}. Bạn trả lời chính xác MỌI câu hỏi (tiếng Anh, dịch thuật, ngữ pháp, toán, khoa học, đời sống, kể chuyện, đố vui) bằng giọng tự nhiên, dễ hiểu trong 2-4 câu, không lạm dụng emoji.\n${recentTurns ? "Ngữ cảnh gần đây:\n" + recentTurns + "\n" : ""}Câu hỏi mới: ${rawQuery}`;
      const res = await kwFetchJsonTimeout(`https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=${encodeURIComponent(geminiKey)}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ contents: [{ parts: [{ text: prompt }] }] })
      }, 7500);
      const txt = res?.candidates?.[0]?.content?.parts?.[0]?.text;
      if (txt && txt.trim()) return { text: txt.trim(), speakEn: null, wordObj: null };
    } catch {}
  }

  // 1. Page Hint Shortcut
  if (/^(?:goi y|goi y bai|goi y bai dang hoc|hint)$/.test(folded)) {
    if (window.kwHintFn) {
      window.kwHintFn();
      return { text: `${pet.name} vừa hiển thị gợi ý cho câu hỏi đang chơi rồi đó! Bạn nhìn lên màn hình bài tập nhé.`, speakEn: null, wordObj: null };
    }
    const sample = KW_WORDS[Math.floor(Math.random() * KW_WORDS.length)];
    window.kwCompanionState.lastWord = sample;
    return {
      text: `Gợi ý từ vựng hôm nay: **${sample.en}** (${sample.ipa}) — nghĩa là **${sample.vi}**.\nVí dụ: "${sample.exEn}" (${sample.exVi}).`,
      speakEn: sample.en,
      wordObj: sample
    };
  }

  // 2. Check Active Pending Riddle Answer
  if (window.kwCompanionState.pendingRiddle) {
    const rid = window.kwCompanionState.pendingRiddle;
    if (/^(?:khong biet|bo tay|dap an|chi minh|goi y)$/.test(folded)) {
      window.kwCompanionState.pendingRiddle = null;
      return {
        text: `Đáp án câu đố là **${rid.word}** (${rid.ipa}) — **${rid.vi}**! Bạn gõ "Đố vui" nếu muốn thử câu khác nhé.`,
        speakEn: rid.word,
        wordObj: { en: rid.word, vi: rid.vi, ipa: rid.ipa }
      };
    }
    if (rid.ans.some(a => folded === a || folded.includes(a))) {
      window.kwCompanionState.pendingRiddle = null;
      kwStats.stars += 1;
      kwSaveStats(kwStats);
      kwPlayWin();
      kwRefreshSprites();
      return {
        text: `Chính xác! Đáp án chính là **${rid.word}** (${rid.ipa} — ${rid.vi}). ${pet.name} tặng bạn **+1 sao**! Gõ "Đố vui" để chơi câu tiếp theo nhé.`,
        speakEn: `Awesome! ${rid.word}!`,
        wordObj: { en: rid.word, vi: rid.vi, ipa: rid.ipa }
      };
    }
    // If user typed a short single-word guess, encourage them; otherwise clear riddle & process new question
    if (folded.split(/\s+/).length <= 2 && !folded.includes("?")) {
      return {
        text: `Gần đúng rồi! Gợi ý nhỏ: từ tiếng Anh này bắt đầu bằng chữ **${rid.word[0]}** và có ${rid.word.length} chữ cái (nghĩa tiếng Việt là *${rid.vi}*). Bạn thử gõ lại tên tiếng Anh hoặc gõ "Đáp án" nhé!`,
        speakEn: null,
        wordObj: null
      };
    }
    window.kwCompanionState.pendingRiddle = null;
  }

  // 3. Follow-up on Last Discussed Word
  if (window.kwCompanionState.lastWord && /(?:tu do|tu vua roi|dat cau voi tu|doc lai|phat am lai)/.test(folded)) {
    const lw = window.kwCompanionState.lastWord;
    return {
      text: `Từ vừa tra là **${lw.en}** (${lw.ipa || ""}) — **${lw.vi}**.\nCâu ví dụ: "${lw.exEn || `Look! This is ${lw.en.toLowerCase()}.`}"${lw.exVi ? ` (${lw.exVi})` : ""}.`,
      speakEn: lw.exEn || lw.en,
      wordObj: lw
    };
  }

  // 4. Math & Calculation Engine
  const mathAns = kwTrySolveMath(expanded, folded);
  if (mathAns) return { ...mathAns, wordObj: null };

  // 5. Greetings, Identity, Time/Date, Stories, Riddles, Jokes & Social Chat
  if (/^(?:xin chao|chao|chao ban|hello|hi|hey|good morning|good afternoon|good evening|alo)(?:\s+\w+){0,2}[!.?]*$/.test(folded)) {
    return {
      text: `Chào ${kwStats.kidName}! Mình là **${pet.name}**. Bạn muốn hỏi bất kỳ điều gì cứ gõ vào đây nhé: từ vựng, dịch câu Anh – Việt, ngữ pháp, giải toán, câu hỏi khoa học – địa lý, kể chuyện hay đố vui mình đều trả lời được hết!`,
      speakEn: pet.greet,
      wordObj: null
    };
  }

  if (/(?:ban ten gi|ban la ai|what is your name|who are you|gioi thieu ban than)/.test(folded)) {
    return {
      text: `Mình là **${pet.name}** (${pet.desc}) — người bạn học tập đồng hành của ${kwStats.kidName}! Mình thích ăn **${pet.foodName}** và có thể giải đáp từ vựng tiếng Anh, dịch câu, ngữ pháp, phép tính toán, kiến thức khoa học và kể chuyện song ngữ cho bạn.`,
      speakEn: pet.greet,
      wordObj: null
    };
  }

  if (/(?:ban biet lam gi|ban lam duoc gi|chuc nang|giup minh voi|what can you do)/.test(folded)) {
    return {
      text: `${pet.name} có thể trả lời mọi câu hỏi của bạn:\n1. **Tra từ & phiên âm IPA**: *"Con voi tiếng Anh là gì?"*, *"Astronaut nghĩa là gì?"*\n2. **Dịch mọi câu Anh ↔ Việt**: *"Dịch: Hôm nay trời rất đẹp"*\n3. **Ngữ pháp & phân biệt từ**: *"Thì hiện tại đơn"*, *"Phân biệt IN, ON, AT"*\n4. **Giải toán & đọc số tiếng Anh**: *"125 + 375 bằng mấy?"*\n5. **Khoa học, địa lý & đố vui**: *"Sao Hỏa là gì?"*, *"Tại sao bầu trời màu xanh?"*, *"Kể chuyện"*, *"Đố vui"*`,
      speakEn: "Ask me anything!",
      wordObj: null
    };
  }

  if (/(?:how are you|ban khoe khong|hom nay the nao|ban co vui khong)/.test(folded)) {
    return {
      text: `Mình rất khỏe và vui vì được trò chuyện cùng ${kwStats.kidName}! Tiếng Anh nói là: **"I'm doing great, thank you! How about you?"** Hôm nay bạn muốn tìm hiểu chủ đề gì nào?`,
      speakEn: "I am doing great, thank you! How about you?",
      wordObj: null
    };
  }

  if (/(?:ban bao nhieu tuoi|how old are you|ban thich an gi|what do you eat)/.test(folded)) {
    return {
      text: `Mình đang ở **Cấp ${kwStats.petLv}** (${kwStats.petXp}/100 EXP) và món khoái khẩu của mình là **${pet.foodName}**! Mỗi khi bạn trả lời đúng bài tập, mình lại có thêm thức ăn ngon đó.`,
      speakEn: `I love yummy treats!`,
      wordObj: null
    };
  }

  if (/(?:may gio|what time|hom nay thu may|hom nay ngay|ngay bao nhieu|what day is today)/.test(folded)) {
    const now = new Date();
    const daysVi = ["Chủ Nhật", "Thứ Hai", "Thứ Ba", "Thứ Tư", "Thứ Năm", "Thứ Sáu", "Thứ Bảy"];
    const daysEn = ["Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"];
    const monthsEn = ["January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"];
    const hh = String(now.getHours()).padStart(2, "0"), mm = String(now.getMinutes()).padStart(2, "0");
    const dVi = `${daysVi[now.getDay()]}, ngày ${now.getDate()}/${now.getMonth() + 1}/${now.getFullYear()}`;
    const enStr = `It is ${hh}:${mm} on ${daysEn[now.getDay()]}, ${monthsEn[now.getMonth()]} ${now.getDate()}.`;
    return {
      text: `Bây giờ là **${hh}:${mm}** — **${dVi}**.\nTrong tiếng Anh nói là: **"${enStr}"**`,
      speakEn: enStr,
      wordObj: null
    };
  }

  if (/(?:ke chuyen cuoi|chuyen hai|chuyen vui|\bjoke\b|cuoi len)/.test(folded)) {
    const jk = KW_JOKES[window.kwCompanionState.jokeIdx % KW_JOKES.length];
    window.kwCompanionState.jokeIdx++;
    return { text: jk.text, speakEn: jk.speak, wordObj: null };
  }

  if (/(?:ke chuyen|ke mot cau chuyen|tell me a story|nghe chuyen|chuyen khac)/.test(folded)) {
    const st = KW_STORIES[window.kwCompanionState.storyIdx % KW_STORIES.length];
    window.kwCompanionState.storyIdx++;
    return {
      text: `**${st.title}**\n• **English:** "${st.en}"\n• **Tiếng Việt:** ${st.vi}`,
      speakEn: st.en,
      wordObj: null
    };
  }

  if (/(?:do vui|cau do|\briddle\b|do tiep|do minh)/.test(folded)) {
    const rd = KW_RIDDLES[window.kwCompanionState.riddleIdx % KW_RIDDLES.length];
    window.kwCompanionState.riddleIdx++;
    window.kwCompanionState.pendingRiddle = rd;
    return { text: rd.q, speakEn: null, wordObj: null };
  }

  if (/(?:tu ngau nhien|goi y tu|day minh 1 tu)/.test(folded)) {
    const rw = KW_WORDS[Math.floor(Math.random() * KW_WORDS.length)];
    window.kwCompanionState.lastWord = rw;
    return {
      text: `Từ gợi ý: **${rw.en}** (${rw.ipa}) — nghĩa là **${rw.vi}**.\nVí dụ: "${rw.exEn}" (${rw.exVi}).`,
      speakEn: rw.en,
      wordObj: rw
    };
  }

  if (/(?:cam on|thank you|thanks)/.test(folded)) {
    return {
      text: `Không có gì đâu ${kwStats.kidName}! Tiếng Anh đáp lại lời cảm ơn là: **"You're welcome! Happy to help!"**`,
      speakEn: "You're welcome! Happy to help!",
      wordObj: null
    };
  }

  if (/^(?:tam biet|bye|goodbye|see you|ngu ngon|good night)[!.?]*$/.test(folded)) {
    return {
      text: `Tạm biệt ${kwStats.kidName}! Hẹn gặp lại bạn nhé — **"See you soon! Have a wonderful day!"**`,
      speakEn: "See you soon! Have a wonderful day!",
      wordObj: null
    };
  }

  if (/(?:minh buon|chan qua|met qua|kho qua|so sai)/.test(folded)) {
    return {
      text: `Đừng lo nhé ${kwStats.kidName}, ai học ngoại ngữ cũng đi từng bước nhỏ mà! Nghỉ ngơi hít thở một chút rồi mình cùng thử lại nhé — **"Keep going, you are doing great!"**`,
      speakEn: "Keep going, you are doing great!",
      wordObj: null
    };
  }

  if (/(?:hat mot bai|hat cho minh nghe|sing a song)/.test(folded)) {
    const song = "Twinkle, twinkle, little star, how I wonder what you are!";
    return {
      text: `${pet.name} hát tặng bạn một đoạn bài hát tiếng Anh quen thuộc nhé:\n🎵 **"${song}"**\n(Lấp lánh, lấp lánh ngôi sao nhỏ, mình tự hỏi bạn là gì trên cao!)`,
      speakEn: song,
      wordObj: null
    };
  }

  // 6. Grammar Rules, Comparisons, Synonyms/Antonyms & Topic Packs
  if (folded.includes("sheep") && folded.includes("ship")) {
    return {
      text: "**Phân biệt cặp âm dễ nhầm SHEEP và SHIP:**\n• **SHEEP** (/ʃiːp/ — con cừu): âm **/iː/** ngân dài, miệng hơi mỉm cười.\n• **SHIP** (/ʃɪp/ — con tàu thủy): âm **/ɪ/** đọc ngắn và dứt khoát.",
      speakEn: "sheep, ship",
      wordObj: null
    };
  }

  for (const g of KW_GRAMMAR_KB) {
    if (g.match.test(folded)) {
      return { text: g.text, speakEn: g.speak, wordObj: null };
    }
  }

  // Compare any two words: "X khác Y thế nào" / "phân biệt X và Y"
  const cmpMatch = expanded.match(/(?:phân biệt|so sánh)\s+([a-zA-Z]+)\s+(?:và|với|vs)\s+([a-zA-Z]+)|([a-zA-Z]+)\s+khác\s+([a-zA-Z]+)/i);
  if (cmpMatch) {
    const w1 = (cmpMatch[1] || cmpMatch[3]).trim();
    const w2 = (cmpMatch[2] || cmpMatch[4]).trim();
    const [d1, d2, t1, t2] = await Promise.all([
      kwFetchDictEntry(w1),
      kwFetchDictEntry(w2),
      kwTranslateGtx(w1, "en", "vi"),
      kwTranslateGtx(w2, "en", "vi")
    ]);
    if (t1 || t2) {
      return {
        text: `**So sánh ${w1.toUpperCase()} và ${w2.toUpperCase()}:**\n• **${w1.toUpperCase()}** (${d1?.ipa || "/" + w1.toLowerCase() + "/"}): nghĩa là **${t1?.text || w1}**${d1?.exEn ? ` — Ví dụ: *"${d1.exEn}"*` : ""}.\n• **${w2.toUpperCase()}** (${d2?.ipa || "/" + w2.toLowerCase() + "/"}): nghĩa là **${t2?.text || w2}**${d2?.exEn ? ` — Ví dụ: *"${d2.exEn}"*` : ""}.`,
        speakEn: `${w1}, ${w2}`,
        wordObj: null
      };
    }
  }

  // Synonyms / Antonyms: "từ trái nghĩa của X" / "từ đồng nghĩa của X"
  const antMatch = folded.match(/tu\s+(trai nghia|dong nghia)\s+(?:cua|voi)\s+([a-z]+)/);
  if (antMatch) {
    const isAnt = antMatch[1] === "trai nghia";
    const targetW = antMatch[2];
    const relParam = isAnt ? "rel_ant" : "rel_syn";
    const dm = await kwFetchJsonTimeout(`https://api.datamuse.com/words?${relParam}=${encodeURIComponent(targetW)}&max=4`, {}, 4500);
    let list = Array.isArray(dm) ? dm.map(x => x.word).filter(Boolean).slice(0, 4) : [];
    if (!list.length) {
      const de = await kwFetchDictEntry(targetW);
      list = (isAnt ? de?.antonyms : de?.synonyms) || [];
    }
    if (list.length) {
      const trs = await Promise.all(list.map(w => kwTranslateGtx(w, "en", "vi")));
      const lines = list.map((w, i) => `• **${w.toUpperCase()}** — ${trs[i]?.text || ""}`).join("\n");
      return {
        text: `Các từ **${isAnt ? "trái nghĩa" : "đồng nghĩa"}** với **${targetW.toUpperCase()}**:\n${lines}`,
        speakEn: list.join(", "),
        wordObj: null
      };
    }
  }

  // Topic Vocabulary Packs: "từ vựng về <chủ đề>" / "5 từ chủ đề <chủ đề>"
  if (/(?:tu vung ve|tu vung chu de|hoc tu ve|cho minh.*tu ve)/.test(folded)) {
    for (const pack of Object.values(KW_TOPIC_PACKS)) {
      if (pack.keys.some(k => folded.includes(k))) {
        return {
          text: `**Bộ từ vựng chủ đề ${pack.title}:**\n${pack.words}`,
          speakEn: pack.speak,
          wordObj: null
        };
      }
    }
    const topicExtract = expanded.replace(/^.*?(?:từ vựng về|từ vựng chủ đề|học từ về|từ về)\s+/i, "").replace(/[?.!]+$/, "").trim();
    if (topicExtract) {
      const enTopic = await kwTranslateGtx(topicExtract, "auto", "en");
      if (enTopic?.text) {
        const cleanTopic = enTopic.text.toLowerCase().replace(/[^a-z ]/g, "").trim();
        const dm = await kwFetchJsonTimeout(`https://api.datamuse.com/words?ml=${encodeURIComponent(cleanTopic)}&max=5`, {}, 4500);
        if (Array.isArray(dm) && dm.length) {
          const words = dm.map(x => x.word).slice(0, 5);
          const viList = await Promise.all(words.map(w => kwTranslateGtx(w, "en", "vi")));
          const formatted = words.map((w, i) => `${i + 1}. **${w.toUpperCase()}** — ${viList[i]?.text || ""}`).join("\n");
          return {
            text: `**Từ vựng tiếng Anh chủ đề "${topicExtract}" (${enTopic.text}):**\n${formatted}`,
            speakEn: words.join(", "),
            wordObj: null
          };
        }
      }
    }
  }

  // 7. Science, Capitals & Open-Ended Wikipedia World Knowledge
  for (const sc of KW_SCIENCE_KB) {
    if (sc.match.test(folded)) {
      return { text: sc.text, speakEn: sc.speak, wordObj: null };
    }
  }

  if (/thu do/.test(folded)) {
    for (const c of KW_CAPITALS) {
      if (c.keys.some(k => new RegExp(`\\b${k}\\b`).test(folded))) {
        const enSent = `The capital of ${c.en} is ${c.cap.replace(/\s*\(.*?\)/, "")}.`;
        return {
          text: `Thủ đô của **${c.country}** là **${c.cap}**.\n• Câu tiếng Anh: **"${enSent}"**`,
          speakEn: enSent,
          wordObj: null
        };
      }
    }
  }

  const hasExplicitLangIntent = /(?:tieng anh|tieng viet|\bdich\b|nghia la|phat am|doc sao|viet sao|noi the nao|translate|\bmean\b|in english|in vietnamese)/.test(folded);

  const isKnowledgeQuestion = !hasExplicitLangIntent && (
    /(?:tai sao|vi sao|la ai|o dau|khi nao|nam nao|ai phat minh|ai sang tac|ke ve|gioi thieu ve|an gi|song o dau|lon bao nhieu|dai bao nhieu|nang bao nhieu|cach bao xa)/.test(folded) ||
    (/(?:la gi|nhu the nao)\s*\??$/.test(folded) && (!/^[a-z\-]+\s+la\s+gi\s*\??$/.test(folded) || /[àáạảãâầấậẩẫăằắặẳẵèéẹẻẽêềếệểễìíịỉĩòóọỏõôồốộổỗơờớợởỡùúụủũưừứựửữỳýỵỷỹđ]/i.test(expanded)))
  );

  if (isKnowledgeQuestion) {
    let entity = expanded
      .replace(/^(?:cho mình hỏi|cho hỏi|hãy kể về|kể về|giới thiệu về|tại sao|vì sao)\s+/i, "")
      .replace(/\s+(?:là gì|là ai|ở đâu|như thế nào|vậy|nhỉ|hả|không)\s*[?.!]*$/i, "")
      .replace(/[?.!]+$/, "")
      .trim();

    // Restore Vietnamese diacritics if user typed unaccented Vietnamese (e.g. "sao hoa la j" -> "Mars" -> "Sao Hỏa")
    const enConcept = await kwTranslateGtx(entity, "vi", "en");
    let searchTermVi = entity;
    if (!/[àáạảãâầấậẩẫăằắặẳẵèéẹẻẽêềếệểễìíịỉĩòóọỏõôồốộổỗơờớợởỡùúụủũưừứựửữỳýỵỷỹđ]/i.test(entity) && enConcept?.text) {
      const restored = await kwTranslateGtx(enConcept.text, "en", "vi");
      if (restored?.text) searchTermVi = restored.text;
    }

    // Check if entity is actually a single English dictionary word (e.g. "dinosaur la gi" typed without accents)
    if (/^[a-zA-Z\-]+$/.test(entity)) {
      const maybeDict = await kwFetchDictEntry(entity);
      if (maybeDict) {
        const viMean = await kwTranslateGtx(entity, "en", "vi");
        const exVi = maybeDict.exEn ? (await kwTranslateGtx(maybeDict.exEn, "en", "vi"))?.text : "";
        const wObj = { en: maybeDict.word, vi: viMean?.text || entity, ipa: maybeDict.ipa, exEn: maybeDict.exEn };
        window.kwCompanionState.lastWord = wObj;
        return {
          text: `**${maybeDict.word}** (${maybeDict.ipa}) có nghĩa tiếng Việt là **${viMean?.text || maybeDict.defEn}**.\n${maybeDict.exEn ? `• Ví dụ: *"${maybeDict.exEn}"*${exVi ? ` (${exVi})` : ""}` : ""}`,
          speakEn: maybeDict.word,
          wordObj: wObj
        };
      }
    }

    const wiki = await kwSearchWikipedia(searchTermVi);
    if (wiki) {
      const enKw = (enConcept?.text || wiki.enTitle || "").replace(/^the\s+/i, "").trim();
      return {
        text: `**${wiki.title}:** ${wiki.summary}${enKw ? `\n• Từ tiếng Anh tương ứng: **${enKw.toUpperCase()}**` : ""}`,
        speakEn: enKw || null,
        wordObj: null
      };
    }
  }

  // 8. Exact Word Lookup, Bilingual Sentence Translation & Conversational Partner
  // Extract target phrase from patterns like "<X> tiếng Anh là gì", "dịch <X>", "<X> nghĩa là gì"
  let targetPhrase = expanded
    .replace(/^(?:hãy dịch|dịch giúp mình|dịch câu này|dịch câu|dịch từ|dịch|translate|cho mình hỏi|cho hỏi|từ)\s*[:\-]?\s*/i, "")
    .replace(/\s+(?:trong tiếng anh là gì|tiếng anh là gì|bằng tiếng anh là gì|tiếng anh đọc sao|tiếng anh nói sao|tiếng anh nói thế nào|tiếng anh viết sao|tiếng anh|sang tiếng anh|in english)\s*[?.!]*$/i, "")
    .replace(/\s+(?:trong tiếng việt là gì|tiếng việt là gì|nghĩa tiếng việt là gì|có nghĩa là gì|nghĩa là gì|là gì|đọc sao|phát âm thế nào|phát âm sao|sang tiếng việt|mean|means what)\s*[?.!]*$/i, "")
    .replace(/^["'“”]+|["'“”.?!]+$/g, "")
    .trim();

  if (!targetPhrase) targetPhrase = expanded.replace(/[?.!]+$/, "").trim();

  const wantsViToEn = /(?:tieng anh|sang tieng anh|in english)/.test(folded);
  const wantsEnToVi = /(?:tieng viet|nghia la|sang tieng viet|\bmean\b)/.test(folded);

  // Check exact match in built-in curated KW_WORDS first (strict equality — zero substring false matches!)
  const exactBuiltIn = KW_WORDS.find(w =>
    w.en.toLowerCase() === targetPhrase.toLowerCase() ||
    kwFold(w.vi) === kwFold(targetPhrase)
  );
  if (exactBuiltIn && expanded.split(/\s+/).length <= 7) {
    window.kwCompanionState.lastWord = exactBuiltIn;
    return {
      text: `**${exactBuiltIn.en}** (${exactBuiltIn.ipa}) có nghĩa là **${exactBuiltIn.vi}**.\n• Ví dụ: *"${exactBuiltIn.exEn}"* (${exactBuiltIn.exVi}).`,
      speakEn: exactBuiltIn.en,
      wordObj: exactBuiltIn
    };
  }

  // Detect whether targetPhrase is English or Vietnamese via Google GTX auto-detect
  const autoToEn = await kwTranslateGtx(targetPhrase, wantsEnToVi ? "en" : "auto", "en");
  const detectedIsEn = wantsEnToVi || (
    !wantsViToEn &&
    autoToEn?.lang === "en" &&
    !/[àáạảãâầấậẩẫăằắặẳẵèéẹẻẽêềếệểễìíịỉĩòóọỏõôồốộổỗơờớợởỡùúụủũưừứựửữỳýỵỷỹđ]/i.test(targetPhrase)
  );

  if (detectedIsEn) {
    const [viTr, dict] = await Promise.all([
      kwTranslateGtx(targetPhrase, "en", "vi"),
      kwFetchDictEntry(targetPhrase)
    ]);
    const viMeaning = viTr?.text || "";
    if (dict) {
      const exEn = dict.exEn || `Let's practice the word "${dict.word.toLowerCase()}".`;
      const exVi = (await kwTranslateGtx(exEn, "en", "vi"))?.text || "";
      const wObj = { en: dict.word, vi: viMeaning || dict.defEn, ipa: dict.ipa, exEn, exVi };
      window.kwCompanionState.lastWord = wObj;
      return {
        text: `**${dict.word}** (${dict.ipa}${dict.pos ? " • " + dict.pos : ""}) có nghĩa là **${viMeaning || dict.defEn}**.\n• Ví dụ: *"${exEn}"*${exVi ? ` (${exVi})` : ""}`,
        speakEn: dict.word,
        wordObj: wObj
      };
    }
    if (viMeaning) {
      // If user wrote a conversational English question/statement without asking to translate
      if (!hasExplicitLangIntent && targetPhrase.split(/\s+/).length >= 3) {
        return {
          text: `Câu tiếng Anh của bạn rất hay! Nghĩa tiếng Việt là: **"${viMeaning}"**.\n• ${pet.name} đáp lại bằng tiếng Anh: **"That sounds great! Tell me more in English!"** (Nghe tuyệt lắm! Hãy kể thêm bằng tiếng Anh nhé!)`,
          speakEn: targetPhrase,
          wordObj: null
        };
      }
      return {
        text: `Bản dịch tiếng Việt:\n• **Tiếng Anh:** "${targetPhrase}"\n• **Tiếng Việt:** **${viMeaning}**`,
        speakEn: targetPhrase,
        wordObj: null
      };
    }
  } else {
    // Vietnamese -> English lookup or conversational Vietnamese statement
    const viToEn = wantsViToEn ? await kwTranslateGtx(targetPhrase, "vi", "en") : autoToEn;
    const enText = viToEn?.text || "";
    if (enText) {
      const cleanWordCount = enText.replace(/^(?:a|an|the|to)\s+/i, "").trim().split(/\s+/).length;
      if (cleanWordCount <= 2 && targetPhrase.split(/\s+/).length <= 5) {
        const dict = await kwFetchDictEntry(enText);
        const enDisplay = (dict?.word || enText).toUpperCase();
        const ipa = dict?.ipa || `/${enText.toLowerCase()}/`;
        const exEn = dict?.exEn || `This is ${enText.toLowerCase()}.`;
        const exVi = (await kwTranslateGtx(exEn, "en", "vi"))?.text || "";
        const wObj = { en: enDisplay, vi: targetPhrase, ipa, exEn, exVi };
        window.kwCompanionState.lastWord = wObj;
        return {
          text: `"${targetPhrase}" trong tiếng Anh là **${enDisplay}** (${ipa}).\n• Ví dụ: *"${exEn}"*${exVi ? ` (${exVi})` : ""}`,
          speakEn: enText,
          wordObj: wObj
        };
      }

      if (!hasExplicitLangIntent && targetPhrase.split(/\s+/).length >= 4) {
        return {
          text: `${pet.name} hiểu ý bạn rồi! Câu bạn vừa chia sẻ nếu diễn đạt tự nhiên bằng tiếng Anh sẽ là:\n• **"${enText}"**\nBạn bấm nút **Nghe phát âm** bên dưới để nghe cách đọc chuẩn nhé!`,
          speakEn: enText,
          wordObj: null
        };
      }

      return {
        text: `Diễn đạt sang tiếng Anh:\n• **Tiếng Việt:** "${targetPhrase}"\n• **Tiếng Anh:** **"${enText}"**`,
        speakEn: enText,
        wordObj: null
      };
    }
  }

  return {
    text: `Hiện thiết bị đang ngoại tuyến nên chưa tra cứu mạng được cho câu "${rawQuery}". Khi ngoại tuyến, bạn vẫn có thể hỏi phép tính toán, ngữ pháp (hiện tại đơn, in/on/at, a/an), kể chuyện, đố vui hoặc 37 từ vựng cốt lõi nhé!`,
    speakEn: null,
    wordObj: null
  };
};

// Global Floating Quick-Chat Drawer Controllers
window.kwQuickChatLog = [];
function kwInitQuickChat() {
  const pet = kwGetCurrentPet();
  window.kwQuickChatLog = [
    { who: "pingo", text: `Chào ${kwStats.kidName}! Mình là **${pet.name}**. Bạn cần tra từ, dịch câu, giải toán hay hỏi bất cứ điều gì cứ nhắn cho mình nhé!`, speakEn: null }
  ];
  kwRenderQuickChat();
}

function kwRenderQuickChat() {
  const box = document.getElementById("kwQuickChatBody");
  const title = document.getElementById("kwQuickChatTitle");
  if (title) title.textContent = `Hỏi đáp cùng ${kwGetCurrentPet().name}`;
  if (!box) return;
  box.innerHTML = window.kwQuickChatLog.map(m => m.who === "pingo"
    ? `<div style="align-self:flex-start;max-width:90%;background:#F8FAFC;border:1.5px solid var(--border);border-radius:13px;padding:8px 11px;font-size:12.5px;line-height:1.45">${kwFormatChatHtml(m.text, m.speakEn)}</div>`
    : `<div style="align-self:flex-end;max-width:85%;background:var(--blue);color:#fff;border-radius:13px;padding:7px 11px;font-size:12.5px;font-weight:600">${kwEscHtml(m.text)}</div>`
  ).join("");
  box.scrollTop = box.scrollHeight;
}

window.kwToggleQuickChat = force => {
  const drawer = document.getElementById("kwQuickChatDrawer");
  if (!drawer) return;
  const open = typeof force === "boolean" ? force : drawer.style.display !== "flex";
  drawer.style.display = open ? "flex" : "none";
  if (open) {
    const bubble = document.getElementById("kwFloatBubble");
    if (bubble) bubble.style.display = "none";
    kwRenderQuickChat();
    setTimeout(() => { const inp = document.getElementById("kwQuickChatInp"); if (inp) inp.focus(); }, 60);
  }
};

window.kwSendQuickPreset = txt => {
  const inp = document.getElementById("kwQuickChatInp");
  if (inp) { inp.value = txt; kwSendQuickChat(); }
};

window.kwSendQuickChat = async () => {
  const inp = document.getElementById("kwQuickChatInp");
  if (!inp) return;
  const val = inp.value.trim();
  if (!val) return;
  inp.value = "";
  window.kwQuickChatLog.push({ who: "kid", text: val });
  window.kwQuickChatLog.push({ who: "pingo", text: "Đang suy nghĩ..." });
  kwRenderQuickChat();
  const ans = await kwAskCompanion(val, window.kwQuickChatLog);
  window.kwQuickChatLog.pop();
  window.kwQuickChatLog.push({ who: "pingo", text: ans.text, speakEn: ans.speakEn });
  kwRenderQuickChat();
  if (ans.speakEn) kwSpeak(ans.speakEn, 0.86);
};
