# Kids English Fun 🎈 — Ứng dụng hỗ trợ học tiếng Anh cho trẻ em (kèm Pingo AI 🐧)

Dự án bao gồm:
1. **Ứng dụng Android gốc (`app/`)**: Lập trình bằng **Kotlin + Jetpack Compose (Material 3)** theo kiến trúc tách lớp (`model`, `data`, `domain`, `audio`, `ui`).
2. **Bản Web tương tác (`web-demo/`)**: Chạy trực tiếp trên trình duyệt máy tính / điện thoại hoặc triển khai tự động lên **GitHub Pages**.

---

## Tính năng nổi bật
- **Linh vật Pingo AI 🐧 (Gia sư nhí di động)**:
  - Tự động di chuyển trên màn hình, bay đến cổ vũ khi bé làm đúng, nhắc phiên âm IPA khi sai hoặc sắp hết giờ, đồng thời hỗ trợ kéo thả tự do.
  - Khung **Chat hỏi đáp thông minh** (giải nghĩa từ, phát âm, câu ví dụ, gợi ý theo màn chơi) hoạt động cả **Offline** và kết nối **Gemini API**.
  - **Luyện phát âm qua Micro (`🎤 Tập nói`)**: Nghe giọng đọc tiếng Anh của bé và chấm điểm/nhận xét trực tiếp.
- **Chế độ Học thẻ từ (Flashcards)**: Lật thẻ 2 mặt, phát âm chuẩn Mỹ (`en-US`), lọc riêng danh sách **Từ hay sai**.
- **3 Mini-game theo 3 cấp độ (Dễ → Trung bình → Khó)**:
  1. **Ghép từ (Word Scramble)**: Thuật toán xáo trộn *Fisher-Yates*, gợi ý chữ đầu ở mức Dễ, thêm chữ nhiễu & đếm ngược 60s ở mức Khó.
  2. **Ghép hình (Picture Matching)**: Lật thẻ ghép cặp hình ảnh – từ vựng trên lưới `2×2`, `3×4`, `4×4`.
  3. **Xác định phiên âm (Phonetics Quiz)**: Đọc ký hiệu IPA & nghe phát âm để chọn từ đúng, ưu tiên cặp âm gần giống (*minimal pairs* như `sheep` `/ʃiːp/` vs `ship` `/ʃɪp/`) ở mức Khó.
- **Học thích ứng (Adaptive Learning)**: Tự động tăng tần suất xuất hiện của những từ bé trả lời sai và mở khóa cấp độ tiếp theo khi đạt $\ge 70\%$ ($\ge 2$ sao).

---

## Cách chạy dự án

### 1. Chạy ứng dụng Android
1. Mở **Android Studio** → **Open** → chọn thư mục `KidsEnglishApp`.
2. Đợi Gradle đồng bộ (JDK 17, Android SDK 35) và bấm **Run ▶**.

### 2. Chạy bản Web hoặc đưa lên GitHub Pages
- **Chạy ngay trên máy**: Mở `web-demo/index.html` bằng Chrome hoặc Edge.
- **Triển khai GitHub Pages tự động**: Dự án đã có sẵn `.github/workflows/pages.yml`. Sau khi đẩy code lên GitHub, vào **Settings → Pages → Build and deployment → Source: GitHub Actions** để nhận đường dẫn web online miễn phí.
