# Pingo English — Ứng dụng hỗ trợ học tiếng Anh cho trẻ em

Đề tài xây dựng phần mềm hỗ trợ học tiếng Anh qua trò chơi tương tác cho trẻ em theo các cấp độ từ dễ đến khó, hỗ trợ chạy trực tiếp trên trình duyệt (Web / Mobile PWA) và thiết bị di động Android.

## Truy cập & Cài đặt

- **Ứng dụng Web trực tuyến:** https://hahnsns574-debug.github.io/KidsEnglishApp/
- **Tệp cài đặt Android (.APK):** [Tải xuống tại GitHub Releases](https://github.com/hahnsns574-debug/KidsEnglishApp/releases)

| Trang | Đường dẫn | Chức năng chính |
| :--- | :--- | :--- |
| **Trang chủ** | [index.html](https://hahnsns574-debug.github.io/KidsEnglishApp/) | Mục tiêu học hàng ngày, từ vựng gợi ý, mã QR cài lên điện thoại. |
| **Quét hình ảnh** | [quet-anh.html](https://hahnsns574-debug.github.io/KidsEnglishApp/quet-anh.html) | Chụp camera hoặc chọn ảnh đồ vật để nhận diện từ tiếng Anh, phiên âm IPA và lưu vào sổ từ. |
| **Đổi linh thú** | [linh-thu.html](https://hahnsns574-debug.github.io/KidsEnglishApp/linh-thu.html) | Chọn 1 trong 5 bạn đồng hành (Pingo, Foxy, Mochi, Leo, Ollie), tra từ và luyện phát âm qua micro. |
| **Bài học & Trò chơi** | [tro-choi.html](https://hahnsns574-debug.github.io/KidsEnglishApp/tro-choi.html) | Thẻ học từ (Flashcards) cùng 4 trò chơi theo 3 mức độ Dễ – Trung bình – Khó. |
| **Tiến độ học tập** | [thanh-tich.html](https://hahnsns574-debug.github.io/KidsEnglishApp/thanh-tich.html) | Sổ tay từ đã thuộc, từ đã quét qua ảnh, từ cần ôn lại và bảng xếp hạng người học. |

## Các trò chơi & Thuật toán chính

1. **Học từ qua thẻ (Flashcards):** Lật thẻ hai mặt xem phiên âm quốc tế (IPA), câu ví dụ song ngữ, hỗ trợ tốc độ đọc chuẩn và đọc chậm.
2. **Ghép từ (Word Scramble):** Xáo trộn chữ cái bằng thuật toán *Fisher-Yates*, gợi ý ký tự đầu ở mức Dễ, bổ sung chữ cái nhiễu và giới hạn thời gian ở mức Khó.
3. **Lật thẻ ghép hình (Picture Matching):** Ghép cặp hình ảnh minh họa và từ tiếng Anh trên lưới `2×2`, `3×4` và `4×4`.
4. **Xác định phiên âm (Phonetics Quiz):** Nghe phát âm kết hợp đọc ký hiệu IPA để chọn từ đúng; ưu tiên các cặp âm gần giống (*minimal pairs* như `sheep` `/ʃiːp/` và `ship` `/ʃɪp/`) ở mức Khó.
5. **Chọn bóng từ vựng (Bubble Word Match):** Nghe từ và chọn nhanh đáp án tương ứng với nghĩa tiếng Việt.
6. **Quét hình ảnh đồ vật (Object Image Scanner):** Nhận diện vật thể thực tế qua camera hoặc tệp ảnh (MobileNet v2 trên Web / Google ML Kit Image Labeling trên Android) để tra từ tiếng Anh, phiên âm IPA, nghĩa tiếng Việt và nghe đọc mẫu.
7. **Ôn tập thích ứng (Adaptive Review):** Ghi nhận lịch sử trả lời đúng/sai của từng từ để ưu tiên lặp lại các từ người học hay nhầm lẫn.

## Cấu trúc mã nguồn

- `app/` — Ứng dụng Android gốc viết bằng **Kotlin** và **Jetpack Compose** (Material 3, Android TextToSpeech, SpeechRecognizer, JUnit 4).
- `web-demo/` — Phiên bản Web đa trang & PWA hỗ trợ cài đặt ra màn hình chính điện thoại iOS / Android và hoạt động ngoại tuyến (`sw.js`).
- `.github/workflows/` — Tự động xuất bản lên GitHub Pages (`pages.yml`) và biên dịch gói cài đặt Android APK (`build-apk.yml`).
