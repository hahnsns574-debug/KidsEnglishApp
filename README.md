# 🌈 Kids Wonderland — Ứng Dụng Học Tiếng Anh Cho Bé Cùng Linh Thú Pingo AI 🐧

[![Mở App Trực Tuyến](https://img.shields.io/badge/🌍_VÀO_APP_TRỰC_TUYẾN-Kids_Wonderland-0284C7?style=for-the-badge)](https://hahnsns574-debug.github.io/KidsEnglishApp/)
[![Tải Android APK](https://img.shields.io/badge/📦_TẢI_FILE_ANDROID-APK_Releases-059669?style=for-the-badge)](https://github.com/hahnsns574-debug/KidsEnglishApp/releases)

Ứng dụng mở **công khai 100% cho cộng đồng** (miễn phí, không cần đăng nhập), hoạt động mượt mà trên cả **Điện thoại (iPhone / Android)** lẫn **Máy tính**, gồm **4 chuyên trang độc lập**:

| Chuyên trang | Đường dẫn truy cập trực tiếp | Nội dung nổi bật |
| :--- | :--- | :--- |
| **1. 🏠 Trang Chủ** | [**Mở Trang Chủ →**](https://hahnsns574-debug.github.io/KidsEnglishApp/) | Cổng chào học viên nhí, Nhiệm vụ hàng ngày mở rương quà `🎁`, Từ vựng nổi bật trong ngày, Quét QR cài App điện thoại & Chia sẻ cộng đồng. |
| **2. 🐧 Linh Thú Pingo** | [**Mở Vương Quốc Linh Thú →**](https://hahnsns574-debug.github.io/KidsEnglishApp/linh-thu.html) | Nuôi Linh Thú Cánh Cụt Chibi tiến hóa (Xoa đầu, Đút kẹo dâu `🍓`, Tắm bọt tuyết `🫧`, Hát), thay **8 phụ kiện thời trang** & **Phòng Gia Sư AI chấm phát âm Micro `🎤`**. |
| **3. 🎮 Trò Chơi** | [**Mở Đấu Trường Trò Chơi →**](https://hahnsns574-debug.github.io/KidsEnglishApp/tro-choi.html) | 3 cấp độ (*Dễ → Vừa → Khó*), 8 chủ đề, **🃏 Thẻ Từ 3D Song Ngữ** + **4 Mini-game** (*Ghép Từ Kẹo, Lật Thẻ Trí Nhớ, Giải Mã IPA, Đập Bong Bóng*). |
| **4. 🏆 Thành Tích** | [**Mở Bảng Vàng Cộng Đồng →**](https://hahnsns574-debug.github.io/KidsEnglishApp/thanh-tich.html) | Chứng nhận học viên nhí, **Bảng Vàng Các Bé Học Giỏi**, bộ sưu tập **8 Huy hiệu danh dự** & Sổ tay ôn tập thông minh (*Adaptive Learning*). |

---

### 📱 Quét Mã QR Mở & Cài Đặt Trực Tiếp Trên Điện Thoại
<img src="https://api.qrserver.com/v1/create-qr-code/?size=180x180&data=https%3A%2F%2Fhahnsns574-debug.github.io%2FKidsEnglishApp%2F" width="165" alt="QR Mở App Kids Wonderland" />

- **Cài App PWA (iPhone & Android):** Quét mã QR → bấm **📲 Cài App** (hoặc *Chia sẻ → Thêm vào Màn hình chính*) để mở tràn màn hình và học được cả khi không có Internet.
- **Cài file `.APK` gốc cho Android:** Tải file `KidsWonderland-Android.apk` tại mục [**Releases**](https://github.com/hahnsns574-debug/KidsEnglishApp/releases).

---

### 🛠️ Kiến trúc công nghệ
- **Android Native (`app/`):** Kotlin + Jetpack Compose (Material 3), Android `TextToSpeech`, `RecognizerIntent` (chấm điểm phát âm), Canvas Chibi Pet Animation, Adaptive Spaced Repetition, JUnit 4.
- **Multi-Page Web & Mobile PWA (`web-demo/`):** HTML5, CSS3 Responsive (`styles.css`), Shared State & AI Core (`app-core.js`), Web Speech API + Web Audio API, Service Worker Offline (`sw.js`).
