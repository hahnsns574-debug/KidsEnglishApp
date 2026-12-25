package com.example.kidsenglish.data

import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.Topic
import com.example.kidsenglish.model.WordItem

object PdfVocabularyBank {
    private val rawData = """
BODY|Head|/hɛd/|Đầu
BODY|Hair|/hɛər/|Tóc
BODY|Face|/feɪs/|Mặt
BODY|Eye|/aɪ/|Mắt
BODY|Eyebrow|/ˈaɪbraʊ/|Lông mày
BODY|Ear|/ɪər/|Tai
BODY|Nose|/nəʊz/|Mũi
BODY|Mouth|/maʊθ/|Miệng
BODY|Tooth|/tuːθ/|Răng
BODY|Tongue|/tʌŋ/|Lưỡi
BODY|Neck|/nɛk/|Cổ
BODY|Shoulder|/ˈʃəʊl.dər/|Vai
BODY|Arm|/ɑːm/|Cánh tay
BODY|Hand|/hænd/|Bàn tay
BODY|Finger|/ˈfɪŋ.ɡər/|Ngón tay
BODY|Chest|/tʃɛst/|Ngực
BODY|Heart|/hɑːt/|Tim
BODY|Stomach|/ˈstʌm.ək/|Bụng
BODY|Back|/bæk/|Lưng
BODY|Leg|/lɛɡ/|Chân
BODY|Knee|/niː/|Đầu gối
BODY|Foot|/fʊt/|Bàn chân
BODY|Toe|/təʊ/|Ngón chân
BODY|Skin|/skɪn/|Da
BODY|Bone|/bəʊn/|Xương
BODY|Blood|/blʌd/|Máu
APPEARANCE|Tall|/tɔːl/|Cao
APPEARANCE|Short|/ʃɔːt/|Thấp
APPEARANCE|Slim|/slɪm/|Mảnh mai
APPEARANCE|Fat|/fæt/|Béo
APPEARANCE|Skinny|/ˈskɪni/|Gầy gò
APPEARANCE|Muscular|/ˈmʌskjələr/|Có cơ bắp
APPEARANCE|Overweight|/ˌəʊvəˈweɪt/|Thừa cân
APPEARANCE|Attractive|/əˈtræktɪv/|Hấp dẫn
APPEARANCE|Ugly|/ˈʌɡli/|Xấu xí
APPEARANCE|Handsome|/ˈhænsəm/|Đẹp trai
APPEARANCE|Beautiful|/ˈbjuːtɪfl/|Xinh đẹp
APPEARANCE|Good-looking|/ˌɡʊdˈlʊkɪŋ/|Ưa nhìn
APPEARANCE|Pale|/peɪl/|Nhợt nhạt
APPEARANCE|Tanned|/tænd/|Rám nắng
APPEARANCE|Freckles|/ˈfreklz/|Tàn nhang
APPEARANCE|Curly hair|/ˈkɜːli heə(r)/|Tóc xoăn
APPEARANCE|Straight hair|/streɪt heə(r)/|Tóc thẳng
APPEARANCE|Blond hair|/blɒnd heə(r)/|Tóc vàng
APPEARANCE|Bald|/bɔːld/|Hói
APPEARANCE|Beard|/bɪəd/|Râu (ở cằm và má)
APPEARANCE|Moustache|/ˈmʌstæʃ/|Ria mép
APPEARANCE|Piercing|/ˈpɪəsɪŋ/|Xỏ khuyên
APPEARANCE|Tattoo|/tæˈtuː/|Hình xăm
APPEARANCE|Elegant|/ˈelɪɡənt/|Thanh lịch
APPEARANCE|Chubby|/ˈtʃʌbi/|Mũm mĩm
APPEARANCE|Plump|/plʌmp/|Đầy đặn
APPEARANCE|Fair skin|/feə skɪn/|Da sáng
APPEARANCE|Dark skin|/dɑːk skɪn/|Da sẫm màu
APPEARANCE|Wrinkles|/ˈrɪŋklz/|Nếp nhăn
PERSONALITY|Friendly|/ˈfrendli/|Thân thiện
PERSONALITY|Kind|/kaɪnd/|Tốt bụng
PERSONALITY|Hard-working|/ˌhɑːd ˈwɜːkɪŋ/|Chăm chỉ
PERSONALITY|Patient|/ˈpeɪʃnt/|Kiên nhẫn
PERSONALITY|Generous|/ˈdʒenərəs/|Hào phóng
PERSONALITY|Polite|/pəˈlaɪt/|Lịch sự
PERSONALITY|Responsible|/rɪˈspɒnsəbl/|Có trách nhiệm
PERSONALITY|Confident|/ˈkɒnfɪdənt/|Tự tin
PERSONALITY|Quiet|/ˈkwaɪət/|Ít nói
PERSONALITY|Shy|/ʃaɪ/|Nhút nhát
PERSONALITY|Talkative|/ˈtɔːkətɪv/|Nói nhiều
PERSONALITY|Cheerful|/ˈtʃɪəfl/|Vui vẻ
PERSONALITY|Brave|/breɪv/|Dũng cảm
PERSONALITY|Optimistic|/ˌɒptɪˈmɪstɪk/|Lạc quan
PERSONALITY|Careful|/ˈkeəfl/|Cẩn thận
PERSONALITY|Lazy|/ˈleɪzi/|Lười biếng
PERSONALITY|Rude|/ruːd/|Thô lỗ
PERSONALITY|Reliable|/rɪˈlaɪəbl/|Đáng tin cậy
PERSONALITY|Creative|/kriˈeɪtɪv/|Sáng tạo
PERSONALITY|Selfish|/ˈselfɪʃ/|Ích kỷ
PERSONALITY|Modest|/ˈmɒdɪst/|Khiêm tốn
PERSONALITY|Honest|/ˈɒnɪst/|Trung thực
PERSONALITY|Calm|/kɑːm/|Điềm tĩnh
PERSONALITY|Stubborn|/ˈstʌbən/|Bướng bỉnh
EMOTIONS|Happy|/ˈhæpi/|Vui vẻ, hạnh phúc
EMOTIONS|Sad|/sæd/|Buồn
EMOTIONS|Angry|/ˈæŋɡri/|Tức giận
EMOTIONS|Excited|/ɪkˈsaɪtɪd/|Hào hứng
EMOTIONS|Nervous|/ˈnɜːvəs/|Lo lắng
EMOTIONS|Scared|/skeəd/|Sợ hãi
EMOTIONS|Surprised|/səˈpraɪzd/|Ngạc nhiên
EMOTIONS|Confused|/kənˈfjuːzd/|Bối rối
EMOTIONS|Bored|/bɔːd/|Chán nản
EMOTIONS|Tired|/ˈtaɪəd/|Mệt mỏi
EMOTIONS|Relaxed|/rɪˈlækst/|Thư giãn
EMOTIONS|Lonely|/ˈləʊnli/|Cô đơn
EMOTIONS|Proud|/praʊd/|Tự hào
EMOTIONS|Embarrassed|/ɪmˈbærəst/|Xấu hổ
EMOTIONS|Frustrated|/ˈfrʌstreɪtɪd/|Bực bội
EMOTIONS|Hopeful|/ˈhəʊpfl/|Hy vọng
EMOTIONS|Grateful|/ˈɡreɪtfl/|Biết ơn
EMOTIONS|Jealous|/ˈdʒeləs/|Ghen tuông
EMOTIONS|Disappointed|/ˌdɪsəˈpɔɪntɪd/|Thất vọng
EMOTIONS|Curious|/ˈkjʊəriəs/|Tò mò
EMOTIONS|Anxious|/ˈæŋkʃəs/|Lo lắng, bất an
EMOTIONS|Content|/kənˈtent/|Hài lòng
EMOTIONS|Energetic|/ˌenəˈdʒetɪk/|Năng động
EMOTIONS|Relieved|/rɪˈliːvd/|Nhẹ nhõm
EMOTIONS|Shocked|/ʃɒkt/|Sốc, choáng váng
EMOTIONS|Miserable|/ˈmɪzərəbl/|Khổ sở, buồn bã
EMOTIONS|Grumpy|/ˈɡrʌmpi/|Cáu kỉnh
FAMILY|Father|/ˈfɑːðə(r)/|Bố, cha
FAMILY|Mother|/ˈmʌðə(r)/|Mẹ
FAMILY|Brother|/ˈbrʌðə(r)/|Anh/em trai
FAMILY|Sister|/ˈsɪstə(r)/|Chị/em gái
FAMILY|Parents|/ˈpeərənts/|Bố mẹ
FAMILY|Son|/sʌn/|Con trai
FAMILY|Daughter|/ˈdɔːtə(r)/|Con gái
FAMILY|Grandfather|/ˈɡrænˌfɑːðə(r)/|Ông nội/ngoại
FAMILY|Grandmother|/ˈɡrænˌmʌðə(r)/|Bà nội/ngoại
FAMILY|Grandparents|/ˈɡrænpeərənts/|Ông bà
FAMILY|Uncle|/ˈʌŋkl/|Chú/cậu/bác trai
FAMILY|Aunt|/ɑːnt/|Cô/dì/bác gái
FAMILY|Cousin|/ˈkʌzn/|Anh/chị/em họ
FAMILY|Nephew|/ˈnefjuː/|Cháu trai (con của anh chị em)
FAMILY|Niece|/niːs/|Cháu gái (con của anh chị em)
FAMILY|Husband|/ˈhʌzbənd/|Chồng
FAMILY|Wife|/waɪf/|Vợ
FAMILY|Children|/ˈtʃɪldrən/|Trẻ em, con cái
FAMILY|Family|/ˈfæməli/|Gia đình
FAMILY|Stepfather|/ˈstɛpfɑːðə(r)/|Cha dượng
FAMILY|Stepmother|/ˈstɛpmʌðə(r)/|Mẹ kế
FAMILY|Stepsister|/ˈstɛpsɪstə(r)/|Chị/em gái kế
FAMILY|Stepbrother|/ˈstɛpbrʌðə(r)/|Anh/em trai kế
FAMILY|Twin|/twɪn/|Anh/em sinh đôi
FAMILY|Relative|/ˈrelətɪv/|Họ hàng
FAMILY|In-law|/ˈɪn lɔː/|Người thân bên chồng/vợ
FAMILY|Single|/ˈsɪŋɡl/|Độc thân
FAMILY|Married|/ˈmærid/|Đã kết hôn
FAMILY|Divorce|/dɪˈvɔːs/|Ly hôn
FAMILY|Orphan|/ˈɔːfən/|Trẻ mồ côi
HOBBIES|Reading|/ˈriːdɪŋ/|Đọc sách
HOBBIES|Cooking|/ˈkʊkɪŋ/|Nấu ăn
HOBBIES|Gardening|/ˈɡɑːdnɪŋ/|Làm vườn
HOBBIES|Painting|/ˈpeɪntɪŋ/|Vẽ tranh
HOBBIES|Singing|/ˈsɪŋɪŋ/|Hát
HOBBIES|Dancing|/ˈdɑːnsɪŋ/|Nhảy múa
HOBBIES|Traveling|/ˈtrævəlɪŋ/|Du lịch
HOBBIES|Photography|/fəˈtɒɡrəfi/|Nhiếp ảnh
HOBBIES|Watching movies|/ˈwɒtʃɪŋ ˈmuːviz/|Xem phim
HOBBIES|Playing games|/ˈpleɪɪŋ ɡeɪmz/|Chơi trò chơi điện tử
HOBBIES|Listening to music|/ˈlɪsənɪŋ tə ˈmjuːzɪk/|Nghe nhạc
HOBBIES|Drawing|/ˈdrɔːɪŋ/|Vẽ
HOBBIES|Writing|/ˈraɪtɪŋ/|Viết
HOBBIES|Hiking|/ˈhaɪkɪŋ/|Đi bộ đường dài
HOBBIES|Cycling|/ˈsaɪklɪŋ/|Đi xe đạp
HOBBIES|Swimming|/ˈswɪmɪŋ/|Bơi lội
HOBBIES|Fishing|/ˈfɪʃɪŋ/|Câu cá
HOBBIES|Playing the guitar|/ˈpleɪɪŋ ɡɪˈtɑː(r)/|Chơi đàn guitar
HOBBIES|Knitting|/ˈnɪtɪŋ/|Đan len
HOBBIES|Baking|/ˈbeɪkɪŋ/|Nướng bánh
HOBBIES|Collecting stamps|/kəˈlektɪŋ stæmps/|Sưu tầm tem
HOBBIES|Playing chess|/ˈpleɪɪŋ tʃes/|Chơi cờ
HOBBIES|Surfing the internet|/ˈsɜːfɪŋ ði ˈɪntənet/|Lướt mạng
HOBBIES|Camping|/ˈkæmpɪŋ/|Cắm trại
HOBBIES|Yoga|/ˈjəʊɡə/|Tập yoga
HOBBIES|Playing the piano|/ˈpleɪɪŋ piˈænəʊ/|Chơi đàn piano
HOBBIES|Martial arts|/ˈmɑːʃl ɑːts/|Võ thuật
HOBBIES|Volunteering|/ˌvɒlənˈtɪərɪŋ/|Làm tình nguyện
FASHION|Shirt|/ʃɜːt/|Áo sơ mi
FASHION|T-shirt|/ˈtiː ʃɜːt/|Áo thun
FASHION|Pants|/pænts/|Quần dài (Anh-Mỹ)
FASHION|Jeans|/dʒiːnz/|Quần bò
FASHION|Skirt|/skɜːt/|Váy ngắn, chân váy
FASHION|Dress|/dres/|Váy liền thân
FASHION|Jacket|/ˈdʒækɪt/|Áo khoác ngắn
FASHION|Coat|/kəʊt/|Áo khoác dài
FASHION|Sweater|/ˈswetə(r)/|Áo len
FASHION|Hoodie|/ˈhʊdi/|Áo hoodie
FASHION|Shorts|/ʃɔːts/|Quần đùi
FASHION|Socks|/sɒks/|Tất/vớ
FASHION|Shoes|/ʃuːz/|Giày
FASHION|Sneakers|/ˈsniːkəz/|Giày thể thao
FASHION|Sandals|/ˈsændlz/|Dép quai, dép xăng đan
FASHION|Boots|/buːts/|Ủng/giày bốt
FASHION|Hat|/hæt/|Mũ (nói chung)
FASHION|Cap|/kæp/|Mũ lưỡi trai
FASHION|Scarf|/skɑːf/|Khăn choàng cổ
FASHION|Gloves|/ɡlʌvz/|Găng tay
FASHION|Tie|/taɪ/|Cà vạt
FASHION|Belt|/belt/|Thắt lưng
FASHION|Sunglasses|/ˈsʌnˌɡlɑːsɪz/|Kính râm
FASHION|Purse|/pɜːs/|Ví đựng tiền
FASHION|Handbag|/ˈhændbæɡ/|Túi xách tay nữ
FASHION|Backpack|/ˈbækpæk/|Ba lô
FASHION|Pajamas|/pəˈdʒɑːməz/|Đồ ngủ
FASHION|Uniform|/ˈjuːnɪfɔːm/|Đồng phục
FASHION|Style|/staɪl/|Phong cách
FASHION|Fabric|/ˈfæbrɪk/|Vải
FASHION|Pattern|/ˈpætn/|Hoa văn
SHOPPING|Buy|/baɪ/|Mua
SHOPPING|Sell|/sel/|Bán
SHOPPING|Shop|/ʃɒp/|Cửa hàng / mua sắm
SHOPPING|Mall|/mɔːl/|Trung tâm thương mại
SHOPPING|Price|/praɪs/|Giá cả
SHOPPING|Discount|/ˈdɪskaʊnt/|Giảm giá
SHOPPING|Sale|/seɪl/|Đợt bán giảm giá
SHOPPING|Bargain|/ˈbɑːɡən/|Món hời / mặc cả
SHOPPING|Cash|/kæʃ/|Tiền mặt
SHOPPING|Receipt|/rɪˈsiːt/|Biên lai
SHOPPING|Credit card|/ˈkrɛdɪt kɑːd/|Thẻ tín dụng
SHOPPING|Checkout|/ˈtʃekaʊt/|Quầy thanh toán
SHOPPING|Try on|/traɪ ɒn/|Thử đồ
SHOPPING|Size|/saɪz/|Cỡ, kích thước
SHOPPING|Fit|/fɪt/|Vừa vặn
SHOPPING|Refund|/ˈriːfʌnd/|Hoàn tiền
SHOPPING|Exchange|/ɪksˈtʃeɪndʒ/|Đổi hàng
SHOPPING|Return|/rɪˈtɜːn/|Trả lại
SHOPPING|Expensive|/ɪkˈspensɪv/|Đắt đỏ
SHOPPING|Cheap|/tʃiːp/|Rẻ tiền
SHOPPING|Shopping cart|/ˈʃɒpɪŋ kɑːt/|Giỏ hàng
SHOPPING|Customer|/ˈkʌstəmə(r)/|Khách hàng
SHOPPING|Shop assistant|/ʃɒp əˈsɪstənt/|Nhân viên bán hàng
SHOPPING|Online shopping|/ˈɒnlaɪn ˈʃɒpɪŋ/|Mua sắm trực tuyến
SHOPPING|Window shopping|/ˈwɪndəʊ ˈʃɒpɪŋ/|Ngắm đồ không mua
SHOPPING|Changing room|/ˈtʃeɪndʒɪŋ ruːm/|Phòng thử đồ
SHOPPING|Queue|/kjuː/|Xếp hàng
SHOPPING|Label|/ˈleɪbl/|Nhãn mác
SHOPPING|Product|/ˈprɒdʌkt/|Sản phẩm
TRAVEL|Travel|/ˈtrævəl/|Du lịch
TRAVEL|Trip|/trɪp/|Chuyến đi
TRAVEL|Journey|/ˈdʒɜːni/|Hành trình
TRAVEL|Tour|/tʊə(r)/|Chuyến tham quan
TRAVEL|Tourist|/ˈtʊərɪst/|Khách du lịch
TRAVEL|Destination|/ˌdestɪˈneɪʃən/|Điểm đến
TRAVEL|Sightseeing|/ˈsaɪtsiːɪŋ/|Tham quan
TRAVEL|Luggage|/ˈlʌɡɪdʒ/|Hành lý
TRAVEL|Passport|/ˈpɑːspɔːt/|Hộ chiếu
TRAVEL|Visa|/ˈviːzə/|Thị thực
TRAVEL|Flight|/flaɪt/|Chuyến bay
TRAVEL|Airport|/ˈeəpɔːt/|Sân bay
TRAVEL|Hotel|/həʊˈtel/|Khách sạn
TRAVEL|Hostel|/ˈhɒstl/|Nhà nghỉ bình dân
TRAVEL|Resort|/rɪˈzɔːt/|Khu nghỉ dưỡng
TRAVEL|Itinerary|/aɪˈtɪnərəri/|Lịch trình
TRAVEL|Booking|/ˈbʊkɪŋ/|Đặt chỗ
TRAVEL|Guide|/ɡaɪd/|Hướng dẫn viên
TRAVEL|Cruise|/kruːz/|Chuyến du thuyền
TRAVEL|Adventure|/ədˈventʃə(r)/|Cuộc phiêu lưu
TRAVEL|Beach|/biːtʃ/|Bãi biển
TRAVEL|Souvenir|/ˌsuːvəˈnɪə(r)/|Quà lưu niệm
TRAVEL|Map|/mæp/|Bản đồ
TRAVEL|Travel agency|/ˈtrævəl ˌeɪdʒənsi/|Công ty du lịch
TRAVEL|Local|/ˈləʊkl/|Người địa phương
TRAVEL|Culture|/ˈkʌltʃə(r)/|Văn hóa
TRAVEL|Budget|/ˈbʌdʒɪt/|Ngân sách
TRAVEL|Travel insurance|/ˈtrævəl ɪnˌʃʊərəns/|Bảo hiểm du lịch
TIME|Time|/taɪm/|Thời gian
TIME|Second|/ˈsekənd/|Giây
TIME|Minute|/ˈmɪnɪt/|Phút
TIME|Hour|/ˈaʊə(r)/|Giờ
TIME|Day|/deɪ/|Ngày
TIME|Week|/wiːk/|Tuần
TIME|Month|/mʌnθ/|Tháng
TIME|Year|/jɪə(r)/|Năm
TIME|Decade|/ˈdekeɪd/|Thập kỷ
TIME|Century|/ˈsentʃəri/|Thế kỷ
TIME|Morning|/ˈmɔːnɪŋ/|Buổi sáng
TIME|Afternoon|/ˌɑːftəˈnuːn/|Buổi chiều
TIME|Evening|/ˈiːvnɪŋ/|Buổi tối
TIME|Night|/naɪt/|Ban đêm
TIME|Midnight|/ˈmɪdnaɪt/|Nửa đêm
TIME|Noon|/nuːn/|Giữa trưa
TIME|Today|/təˈdeɪ/|Hôm nay
TIME|Yesterday|/ˈjestədeɪ/|Hôm qua
TIME|Tomorrow|/təˈmɒrəʊ/|Ngày mai
TIME|Weekday|/ˈwiːkdeɪ/|Ngày trong tuần
TIME|Weekend|/ˌwiːkˈend/|Cuối tuần
TIME|Calendar|/ˈkælɪndə(r)/|Lịch
TIME|Date|/deɪt/|Ngày tháng
TIME|Early|/ˈɜːli/|Sớm
TIME|Late|/leɪt/|Muộn
TIME|On time|/ɒn taɪm/|Đúng giờ
SCHOOL|School|/skuːl/|Trường học
SCHOOL|Classroom|/ˈklɑːsruːm/|Lớp học
SCHOOL|Teacher|/ˈtiːtʃə(r)/|Giáo viên
SCHOOL|Student|/ˈstjuːdnt/|Học sinh
SCHOOL|Principal|/ˈprɪnsəpl/|Hiệu trưởng
SCHOOL|Subject|/ˈsʌbdʒɪkt/|Môn học
SCHOOL|Math|/mæθ/|Toán học
SCHOOL|Science|/ˈsaɪəns/|Khoa học
SCHOOL|History|/ˈhɪstri/|Lịch sử
SCHOOL|Literature|/ˈlɪtrətʃə(r)/|Văn học
SCHOOL|Homework|/ˈhəʊmwɜːk/|Bài tập về nhà
SCHOOL|Exam|/ɪɡˈzæm/|Kỳ thi
SCHOOL|Test|/test/|Bài kiểm tra
SCHOOL|Score|/skɔː(r)/|Điểm số
SCHOOL|Grade|/ɡreɪd/|Lớp/Điểm số
SCHOOL|Textbook|/ˈtekstbʊk/|Sách giáo khoa
SCHOOL|Notebook|/ˈnəʊtbʊk/|Vở
SCHOOL|Pencil|/ˈpensl/|Bút chì
SCHOOL|Pen|/pen/|Bút mực
SCHOOL|Ruler|/ˈruːlə(r)/|Thước kẻ
SCHOOL|Eraser|/ɪˈreɪzə(r)/|Cục tẩy
SCHOOL|Chalk|/tʃɔːk/|Phấn viết bảng
SCHOOL|Blackboard|/ˈblækbɔːd/|Bảng đen
SCHOOL|Desk|/desk/|Bàn học
SCHOOL|Chair|/tʃeə(r)/|Ghế
SCHOOL|Library|/ˈlaɪbrəri/|Thư viện
SCHOOL|Recess|/ˈriːses/|Giờ ra chơi
SCHOOL|Assembly|/əˈsembli/|Buổi tập trung
FRIENDS|Friend|/frend/|Bạn bè
FRIENDS|Best friend|/best frend/|Bạn thân nhất
FRIENDS|Buddy|/ˈbʌdi/|Bạn thân (thân mật)
FRIENDS|Mate|/meɪt/|Bạn (Anh)
FRIENDS|Pal|/pæl/|Bạn (thân mật)
FRIENDS|Classmate|/ˈklɑːsmeɪt/|Bạn cùng lớp
FRIENDS|Roommate|/ˈruːmmeɪt/|Bạn cùng phòng
FRIENDS|Teammate|/ˈtiːmmeɪt/|Đồng đội
FRIENDS|Childhood friend|/ˈtʃaɪldhʊd frend/|Bạn thuở nhỏ
FRIENDS|Companion|/kəmˈpænjən/|Người đồng hành
FRIENDS|Acquaintance|/əˈkweɪntəns/|Người quen
FRIENDS|Close friend|/kləʊs frend/|Bạn thân thiết
FRIENDS|Loyal|/ˈlɔɪəl/|Trung thành
FRIENDS|Trustworthy|/ˈtrʌstwɜːði/|Đáng tin cậy
FRIENDS|Supportive|/səˈpɔːtɪv/|Hay giúp đỡ, ủng hộ
FRIENDS|Caring|/ˈkeərɪŋ/|Quan tâm
FRIENDS|Funny|/ˈfʌni/|Hài hước
FRIENDS|Helpful|/ˈhelpfl/|Hay giúp đỡ
FRIENDS|Outgoing|/ˈaʊtɡəʊɪŋ/|Cởi mở
FRIENDS|Sociable|/ˈsəʊʃəbl/|Hòa đồng
FRIENDS|Respectful|/rɪˈspektfl/|Tôn trọng
WEATHER|Sunny|/ˈsʌni/|Nắng
WEATHER|Cloudy|/ˈklaʊdi/|Nhiều mây
WEATHER|Rainy|/ˈreɪni/|Mưa
WEATHER|Windy|/ˈwɪndi/|Gió
WEATHER|Stormy|/ˈstɔːmi/|Có bão, giông
WEATHER|Snowy|/ˈsnəʊi/|Có tuyết
WEATHER|Hot|/hɒt/|Nóng
WEATHER|Cold|/kəʊld/|Lạnh
WEATHER|Warm|/wɔːm/|Ấm áp
WEATHER|Cool|/kuːl/|Mát mẻ
WEATHER|Foggy|/ˈfɒɡi/|Có sương mù
WEATHER|Humid|/ˈhjuːmɪd/|Ẩm, có độ ẩm cao
WEATHER|Dry|/draɪ/|Khô ráo
WEATHER|Thunder|/ˈθʌndə(r)/|Sấm
WEATHER|Lightning|/ˈlaɪtnɪŋ/|Sét
WEATHER|Breeze|/briːz/|Gió nhẹ
WEATHER|Hail|/heɪl/|Mưa đá
WEATHER|Drizzle|/ˈdrɪzl/|Mưa phùn
WEATHER|Shower|/ˈʃaʊə(r)/|Mưa rào
WEATHER|Temperature|/ˈtemprətʃə(r)/|Nhiệt độ
WEATHER|Degree|/dɪˈɡriː/|Độ (nhiệt độ)
WEATHER|Forecast|/ˈfɔːkɑːst/|Dự báo thời tiết
WEATHER|Climate|/ˈklaɪmət/|Khí hậu
WEATHER|Heatwave|/ˈhiːtweɪv/|Đợt nắng nóng
WEATHER|Cold front|/kəʊld frʌnt/|Khối khí lạnh
WEATHER|Frost|/frɒst/|Sương giá
WEATHER|Drought|/draʊt/|Hạn hán
WEATHER|Flood|/flʌd/|Lũ lụt
WEATHER|Rainbow|/ˈreɪnbəʊ/|Cầu vồng
ENVIRONMENT|Environment|/ɪnˈvaɪrənmənt/|Môi trường
ENVIRONMENT|Pollution|/pəˈluːʃn/|Ô nhiễm
ENVIRONMENT|Deforestation|/diːˌfɒrɪˈsteɪʃn/|Nạn phá rừng
ENVIRONMENT|Climate change|/ˈklaɪmət tʃeɪndʒ/|Biến đổi khí hậu
ENVIRONMENT|Global warming|/ˌɡləʊbl ˈwɔːmɪŋ/|Sự nóng lên toàn cầu
ENVIRONMENT|Greenhouse effect|/ˈɡriːnhaʊs ɪˌfekt/|Hiệu ứng nhà kính
ENVIRONMENT|Renewable energy|/rɪˈnjuːəbl ˈenədʒi/|Năng lượng tái tạo
ENVIRONMENT|Solar power|/ˈsəʊlə ˈpaʊə(r)/|Năng lượng mặt trời
ENVIRONMENT|Wind energy|/wɪnd ˈenədʒi/|Năng lượng gió
ENVIRONMENT|Fossil fuels|/ˈfɒsl ˌfjuːəlz/|Nhiên liệu hóa thạch
ENVIRONMENT|Emissions|/ɪˈmɪʃnz/|Khí thải
ENVIRONMENT|Carbon footprint|/ˌkɑːbən ˈfʊtprɪnt/|Dấu chân carbon
ENVIRONMENT|Sustainability|/səˌsteɪnəˈbɪləti/|Tính bền vững
ENVIRONMENT|Recycle|/ˌriːˈsaɪkl/|Tái chế
ENVIRONMENT|Reusable|/ˌriːˈjuːzəbl/|Có thể tái sử dụng
ENVIRONMENT|Biodegradable|/ˌbaɪəʊdɪˈɡreɪdəbl/|Phân hủy sinh học được
ENVIRONMENT|Waste|/weɪst/|Rác thải
ENVIRONMENT|Landfill|/ˈlændfɪl/|Bãi rác
ENVIRONMENT|Ecosystem|/ˈiːkəʊsɪstəm/|Hệ sinh thái
ENVIRONMENT|Biodiversity|/ˌbaɪəʊdaɪˈvɜːsəti/|Đa dạng sinh học
ENVIRONMENT|Conservation|/ˌkɒnsəˈveɪʃn/|Bảo tồn
ENVIRONMENT|Habitat|/ˈhæbɪtæt/|Môi trường sống
ENVIRONMENT|Natural resources|/ˈnætʃrəl rɪˈsɔːsɪz/|Tài nguyên thiên nhiên
ENVIRONMENT|Organic|/ɔːˈɡænɪk/|Hữu cơ
ENVIRONMENT|Contaminate|/kənˈtæmɪneɪt/|Làm ô nhiễm
ENVIRONMENT|Extinct|/ɪkˈstɪŋkt/|Tuyệt chủng
ANIMALS|Hamster|/ˈhæmstə(r)/|Chuột hamster
ANIMALS|Parrot|/ˈpærət/|Con vẹt
ANIMALS|Goldfish|/ˈɡəʊldfɪʃ/|Cá vàng
ANIMALS|Turtle|/ˈtɜːtl/|Con rùa
ANIMALS|Guinea pig|/ˈɡɪni pɪɡ/|Chuột lang
ANIMALS|Ferret|/ˈferɪt/|Chồn sương
ANIMALS|Hedgehog|/ˈhedʒhɒɡ/|Nhím gai
ANIMALS|Lizard|/ˈlɪzəd/|Thằn lằn
ANIMALS|Snake|/sneɪk/|Con rắn
ANIMALS|Puppy|/ˈpʌpi/|Chó con
ANIMALS|Kitten|/ˈkɪtn/|Mèo con
ANIMALS|Canary|/kəˈneəri/|Chim hoàng yến
ANIMALS|Cockatiel|/ˌkɒkəˈtiːl/|Vẹt mào Úc
ANIMALS|Chinchilla|/ˌtʃɪnˈtʃɪlə/|Sóc chuột
ANIMALS|Duck|/dʌk/|Con vịt
ANIMALS|Chicken|/ˈtʃɪkɪn/|Gà
ANIMALS|Rooster|/ˈruːstə(r)/|Gà trống
ANIMALS|Goat|/ɡəʊt/|Con dê
ANIMALS|Horse|/hɔːs/|Con ngựa
ANIMALS|Cow|/kaʊ/|Con bò
ANIMALS|Donkey|/ˈdɒŋki/|Con lừa
ANIMALS|Alpaca|/ælˈpækə/|Lạc đà alpaca
ANIMALS|Goose|/ɡuːs/|Con ngỗng
ANIMALS|Lion|/ˈlaɪən/|Sư tử
ANIMALS|Elephant|/ˈelɪfənt/|Voi
ANIMALS|Giraffe|/dʒəˈrɑːf/|Hươu cao cổ
ANIMALS|Zebra|/ˈzebrə/|Ngựa vằn
ANIMALS|Bear|/beə(r)/|Gấu
ANIMALS|Deer|/dɪə(r)/|Hươu, nai
ANIMALS|Dolphin|/ˈdɒlfɪn/|Cá heo
ANIMALS|Whale|/weɪl/|Cá voi
FOOD|Bread|/bred/|Bánh mì
FOOD|Rice|/raɪs/|Cơm, gạo
FOOD|Noodles|/ˈnuːdlz/|Mì
FOOD|Meat|/miːt/|Thịt
FOOD|Fish|/fɪʃ/|Cá
FOOD|Pork|/pɔːk/|Thịt lợn
FOOD|Beef|/biːf/|Thịt bò
FOOD|Egg|/eɡ/|Trứng
FOOD|Milk|/mɪlk/|Sữa
FOOD|Cheese|/tʃiːz/|Phô mai
FOOD|Butter|/ˈbʌtə(r)/|Bơ
FOOD|Salad|/ˈsæləd/|Món salad
FOOD|Soup|/suːp/|Súp
FOOD|Pizza|/ˈpiːtsə/|Bánh pizza
FOOD|Hamburger|/ˈhæmbɜːɡə(r)/|Bánh hamburger
FOOD|Sausage|/ˈsɒsɪdʒ/|Xúc xích
FOOD|Watermelon|/ˈwɔːtəmelən/|Dưa hấu
FOOD|Grapes|/ɡreɪps/|Nho
FOOD|Carrot|/ˈkærət/|Cà rốt
FOOD|Potato|/pəˈteɪtəʊ/|Khoai tây
FOOD|Onion|/ˈʌnjən/|Hành tây
FOOD|Tomato|/təˈmɑːtəʊ/|Cà chua
FOOD|Ice cream|/ˈaɪs kriːm/|Kem
FOOD|Chocolate|/ˈtʃɒklət/|Sô cô la
FOOD|Cake|/keɪk/|Bánh ngọt
FOOD|Candy|/ˈkændi/|Kẹo
DRINKS|Water|/ˈwɔːtə(r)/|Nước
DRINKS|Mineral water|/ˈmɪnərəl ˈwɔːtə(r)/|Nước khoáng
DRINKS|Juice|/dʒuːs/|Nước ép
DRINKS|Orange juice|/ˈɒrɪndʒ dʒuːs/|Nước cam
DRINKS|Apple juice|/ˈæpl dʒuːs/|Nước táo
DRINKS|Soy milk|/ˈsɔɪ mɪlk/|Sữa đậu nành
DRINKS|Coffee|/ˈkɒfi/|Cà phê
DRINKS|Iced coffee|/aɪst ˈkɒfi/|Cà phê đá
DRINKS|Tea|/tiː/|Trà
DRINKS|Green tea|/ɡriːn tiː/|Trà xanh
DRINKS|Black tea|/blæk tiː/|Trà đen
DRINKS|Herbal tea|/ˈhɜːbl tiː/|Trà thảo mộc
DRINKS|Bubble tea|/ˈbʌbl tiː/|Trà sữa trân châu
DRINKS|Smoothie|/ˈsmuːði/|Sinh tố
DRINKS|Milkshake|/ˈmɪlkʃeɪk/|Sữa lắc
DRINKS|Soft drink|/sɒft drɪŋk/|Nước ngọt
DRINKS|Soda|/ˈsəʊdə/|Nước ngọt có ga
DRINKS|Cola|/ˈkəʊlə/|Nước ngọt vị cola
DRINKS|Lemonade|/ˌleməˈneɪd/|Nước chanh
DRINKS|Coconut water|/ˈkəʊkənʌt ˈwɔːtə(r)/|Nước dừa
DRINKS|Energy drink|/ˈenədʒi drɪŋk/|Nước tăng lực
DRINKS|Alcohol|/ˈælkəhɒl/|Đồ uống có cồn
DRINKS|Beer|/bɪə(r)/|Bia
DRINKS|Wine|/waɪn/|Rượu vang
DRINKS|Red wine|/red waɪn/|Rượu vang đỏ
DRINKS|White wine|/waɪt waɪn/|Rượu vang trắng
DRINKS|Cocktail|/ˈkɒkteɪl/|Cocktail
DRINKS|Champagne|/ʃæmˈpeɪn/|Sâm panh
COLORS|Black|/blæk/|Màu đen
COLORS|White|/waɪt/|Màu trắng
COLORS|Pink|/pɪŋk/|Màu hồng
COLORS|Purple|/ˈpɜːrpəl/|Màu tím
COLORS|Brown|/braʊn/|Màu nâu
COLORS|Grey|/ɡreɪ/|Màu xám
COLORS|Light|/laɪt/|Nhạt, sáng (màu)
COLORS|Dark|/dɑːrk/|Đậm (màu)
COLORS|Gold|/ɡoʊld/|Màu vàng ánh kim
COLORS|Silver|/ˈsɪlvər/|Màu bạc
COLORS|Beige|/beɪʒ/|Màu be
COLORS|Navy|/ˈneɪvi/|Màu xanh hải quân
COLORS|Turquoise|/ˈtɜːrkwɔɪz/|Màu ngọc lam
COLORS|Burgundy|/ˈbɜːrɡəndi/|Màu đỏ rượu vang
COLORS|Lavender|/ˈlævəndər/|Màu tím oải hương
COLORS|Coral|/ˈkɒrəl/|Màu san hô
COLORS|Magenta|/məˈdʒentə/|Màu hồng tím
COLORS|Peach|/piːtʃ/|Màu đào
COLORS|Mint|/mɪnt/|Màu xanh bạc hà
COLORS|Olive|/ˈɒlɪv/|Màu ô liu
COLORS|Crimson|/ˈkrɪmzən/|Màu đỏ thẫm
COLORS|Ivory|/ˈaɪvəri/|Màu ngà voi
COLORS|Slate|/sleɪt/|Màu xám xanh
JOBS|Doctor|/ˈdɒktə(r)/|Bác sĩ
JOBS|Nurse|/nɜːs/|Y tá, điều dưỡng
JOBS|Engineer|/ˌendʒɪˈnɪə(r)/|Kỹ sư
JOBS|Lawyer|/ˈlɔːjə(r)/|Luật sư
JOBS|Accountant|/əˈkaʊntənt/|Kế toán
JOBS|Architect|/ˈɑːkɪtekt/|Kiến trúc sư
JOBS|Chef|/ʃef/|Đầu bếp
JOBS|Waiter|/ˈweɪtə(r)/|Bồi bàn nam
JOBS|Waitress|/ˈweɪtrəs/|Bồi bàn nữ
JOBS|Police officer|/pəˈliːs ˈɒfɪsə(r)/|Cảnh sát
JOBS|Firefighter|/ˈfaɪəfaɪtə(r)/|Lính cứu hỏa
JOBS|Pilot|/ˈpaɪlət/|Phi công
JOBS|Flight attendant|/ˈflaɪt əˌtendənt/|Tiếp viên hàng không
JOBS|Soldier|/ˈsəʊldʒə(r)/|Lính
JOBS|Farmer|/ˈfɑːmə(r)/|Nông dân
JOBS|Mechanic|/məˈkænɪk/|Thợ máy
JOBS|Driver|/ˈdraɪvə(r)/|Tài xế
JOBS|Journalist|/ˈdʒɜːnəlɪst/|Nhà báo
JOBS|Photographer|/fəˈtɒɡrəfə(r)/|Nhiếp ảnh gia
JOBS|Artist|/ˈɑːtɪst/|Họa sĩ/nghệ sĩ
JOBS|Musician|/mjuˈzɪʃn/|Nhạc sĩ/nhạc công
JOBS|Actor|/ˈæktə(r)/|Nam diễn viên
JOBS|Actress|/ˈæktrəs/|Nữ diễn viên
JOBS|Scientist|/ˈsaɪəntɪst/|Nhà khoa học
JOBS|Researcher|/rɪˈsɜːtʃə(r)/|Nhà nghiên cứu
JOBS|Businessman|/ˈbɪznəsmən/|Doanh nhân nam
JOBS|Businesswoman|/ˈbɪznəswʊmən/|Doanh nhân nữ
JOBS|Manager|/ˈmænɪdʒə(r)/|Quản lý
TRAFFIC|Traffic|/ˈtræfɪk/|Giao thông
TRAFFIC|Traffic jam|/ˈtræfɪk dʒæm/|Tắc đường
TRAFFIC|Traffic light|/ˈtræfɪk laɪt/|Đèn giao thông
TRAFFIC|Transport|/ˈtrænspɔːt/|Giao thông vận tải
TRAFFIC|Vehicle|/ˈviːəkl/|Phương tiện giao thông
TRAFFIC|Car|/kɑː(r)/|Ô tô
TRAFFIC|Bus|/bʌs/|Xe buýt
TRAFFIC|Taxi|/ˈtæksi/|Xe taxi
TRAFFIC|Motorbike|/ˈməʊtəbaɪk/|Xe máy
TRAFFIC|Bicycle|/ˈbaɪsɪkl/|Xe đạp
TRAFFIC|Train|/treɪn/|Tàu hỏa
TRAFFIC|Underground|/ˈʌndəɡraʊnd/|Tàu điện ngầm
TRAFFIC|Plane|/pleɪn/|Máy bay
TRAFFIC|Boat|/bəʊt/|Thuyền
TRAFFIC|Ferry|/ˈferi/|Phà
TRAFFIC|Road|/rəʊd/|Đường
TRAFFIC|Street|/striːt/|Đường phố
TRAFFIC|Lane|/leɪn/|Làn đường
TRAFFIC|Junction|/ˈdʒʌŋkʃn/|Giao lộ
TRAFFIC|Roundabout|/ˈraʊndəbaʊt/|Vòng xuyến/bùng binh
TRAFFIC|Pedestrian crossing|/pəˌdestriən ˈkrɒsɪŋ/|Vạch sang đường
TRAFFIC|Pavement|/ˈpeɪvmənt/|Vỉa hè
TRAFFIC|Bus stop|/ˈbʌs stɒp/|Trạm xe buýt
TRAFFIC|Station|/ˈsteɪʃn/|Nhà ga
TRAFFIC|Ticket|/ˈtɪkɪt/|Vé
TRAFFIC|Fare|/feə(r)/|Tiền vé, cước đi lại
TRAFFIC|Passenger|/ˈpæsɪndʒə(r)/|Hành khách
NATURE|Nature|/ˈneɪtʃə(r)/|Thiên nhiên
NATURE|Landscape|/ˈlændskeɪp/|Phong cảnh
NATURE|Mountain|/ˈmaʊntən/|Núi
NATURE|Hill|/hɪl/|Đồi
NATURE|Valley|/ˈvæli/|Thung lũng
NATURE|Forest|/ˈfɒrɪst/|Rừng
NATURE|Jungle|/ˈdʒʌŋɡl/|Rừng rậm nhiệt đới
NATURE|River|/ˈrɪvə(r)/|Sông
NATURE|Stream|/striːm/|Suối
NATURE|Lake|/leɪk/|Hồ
NATURE|Pond|/pɒnd/|Ao
NATURE|Waterfall|/ˈwɔːtəfɔːl/|Thác nước
NATURE|Ocean|/ˈəʊʃn/|Đại dương
NATURE|Sea|/siː/|Biển
NATURE|Island|/ˈaɪlənd/|Đảo
NATURE|Coast|/kəʊst/|Bờ biển
NATURE|Desert|/ˈdezət/|Sa mạc
NATURE|Cave|/keɪv/|Hang động
NATURE|Cliff|/klɪf/|Vách đá
NATURE|Volcano|/vɒlˈkeɪnəʊ/|Núi lửa
NATURE|Rock|/rɒk/|Đá, tảng đá
NATURE|Soil|/sɔɪl/|Đất
NATURE|Sand|/sænd/|Cát
NATURE|Tree|/triː/|Cây
NATURE|Leaf|/liːf/|Lá cây
NATURE|Flower|/ˈflaʊə(r)/|Hoa
NATURE|Grass|/ɡrɑːs/|Cỏ
NATURE|Sunlight|/ˈsʌnlaɪt/|Ánh nắng
BUSINESS|Agenda|/əˈdʒen.də/|Chương trình nghị sự
BUSINESS|Asset|/ˈæs.et/|Tài sản
BUSINESS|Branding|/ˈbræn.dɪŋ/|Xây dựng thương hiệu
BUSINESS|Client|/ˈklaɪ.ənt/|Khách hàng
BUSINESS|Collaboration|/kəˌlæb.əˈreɪ.ʃn/|Sự hợp tác
BUSINESS|Competitor|/kəmˈpetɪtə(r)/|Đối thủ cạnh tranh
BUSINESS|Contract|/ˈkɑːn.trækt/|Hợp đồng
BUSINESS|Deadline|/ˈded.laɪn/|Hạn chót
BUSINESS|Delegate|/ˈdel.ɪ.ɡeɪt/|Phân công
BUSINESS|Entrepreneur|/ˌɒntrəprəˈnɜː(r)/|Doanh nhân
BUSINESS|Feedback|/ˈfiːd.bæk/|Phản hồi
BUSINESS|Incentive|/ɪnˈsen.tɪv/|Động lực, khuyến khích
BUSINESS|Inventory|/ˈɪn.vən.tɔːr.i/|Hàng tồn kho
BUSINESS|Invoice|/ˈɪn.vɔɪs/|Hóa đơn
BUSINESS|Leadership|/ˈliːdəʃɪp/|Sự lãnh đạo
BUSINESS|Liability|/ˌlaɪəˈbɪləti/|Trách nhiệm pháp lý
BUSINESS|Merger|/ˈmɜːdʒə(r)/|Sáp nhập
BUSINESS|Negotiation|/nɪˌɡəʊʃiˈeɪʃn/|Đàm phán
BUSINESS|Profit|/ˈprɒfɪt/|Lợi nhuận
BUSINESS|Proposal|/prəˈpoʊ.zəl/|Đề xuất
BUSINESS|Revenue|/ˈrev.ə.njuː/|Doanh thu
BUSINESS|Stakeholder|/ˈsteɪkhəʊldə(r)/|Bên liên quan
BUSINESS|Strategy|/ˈstrætədʒi/|Chiến lược
GREETINGS|Hello|/həˈloʊ/|Xin chào
GREETINGS|Hi|/haɪ/|Chào
GREETINGS|Goodbye|/ˌɡʊdˈbaɪ/|Tạm biệt
GREETINGS|Good morning|/ˌɡʊd ˈmɔːr.nɪŋ/|Chào buổi sáng
GREETINGS|Good evening|/ˌɡʊd ˈiːv.nɪŋ/|Chào buổi tối
GREETINGS|Nice to meet you|/naɪs tə miːt juː/|Rất vui được gặp bạn
GREETINGS|My name is|/maɪ neɪm ɪz/|Tên tôi là
GREETINGS|Introduce|/ˌɪn.trəˈduːs/|Giới thiệu
GREETINGS|Occupation|/ˌɒkjuˈpeɪʃn/|Nghề nghiệp
GREETINGS|Hobby|/ˈhɒbi/|Sở thích
GREETINGS|Come from|/kʌm frəm/|Đến từ
GREETINGS|Live|/lɪv/|Sống
GREETINGS|Years old|/jɪəz əʊld/|Tuổi
GREETINGS|Please|/pliːz/|Làm ơn
GREETINGS|Thank you|/θæŋk juː/|Cảm ơn
GREETINGS|How are you|/haʊ ɑː juː/|Bạn khỏe không
ART|Art|/ɑːt/|Nghệ thuật
ART|Sculpture|/ˈskʌlptʃə(r)/|Tác phẩm điêu khắc
ART|Gallery|/ˈɡæləri/|Phòng triển lãm
ART|Exhibit|/ɪɡˈzɪbɪt/|Triển lãm, trưng bày
ART|Canvas|/ˈkænvəs/|Vải vẽ
ART|Abstract|/ˈæbstrækt/|Trừu tượng
ART|Realism|/ˈrɪəlɪzəm/|Chủ nghĩa hiện thực
ART|Portrait|/ˈpɔːtreɪt/|Chân dung
ART|Color palette|/ˈkʌlə ˈpælət/|Bảng màu
ART|Brushstroke|/ˈbrʌʃstrəʊk/|Nét cọ
ART|Inspiration|/ˌɪnspəˈreɪʃn/|Cảm hứng
ART|Creativity|/ˌkriːeɪˈtɪvəti/|Sự sáng tạo
ART|Critic|/ˈkrɪtɪk/|Nhà phê bình
ART|Aesthetic|/iːsˈθetɪk/|Thuộc về thẩm mỹ
ART|Visual art|/ˈvɪʒuəl ɑːt/|Nghệ thuật thị giác
ART|Performance|/pəˈfɔːməns/|Biểu diễn
ART|Stage|/steɪdʒ/|Sân khấu
ART|Dancer|/ˈdɑːnsə(r)/|Vũ công
ART|Choreography|/ˌkɒriˈɒɡrəfi/|Biên đạo múa
ART|Theater|/ˈθɪətə(r)/|Nhà hát
ART|Film|/fɪlm/|Phim ảnh
ART|Director|/dəˈrektə(r)/|Đạo diễn
ART|Scene|/siːn/|Cảnh (trong phim/kịch)
ART|Soundtrack|/ˈsaʊndtræk/|Nhạc phim
ART|Audience|/ˈɔːdiəns/|Khán giả
TECH|Algorithm|/ˈæl.ɡə.rɪ.ðəm/|Thuật toán
TECH|Bandwidth|/ˈbænd.wɪdθ/|Băng thông
TECH|Browser|/ˈbraʊ.zər/|Trình duyệt
TECH|Cache|/kæʃ/|Bộ nhớ đệm
TECH|Cloud|/klaʊd/|Đám mây (điện toán đám mây)
TECH|Cookie|/ˈkʊk.i/|Tập tin tạm
TECH|Cybersecurity|/ˌsaɪ.bər.sɪˈkjʊr.ə.ti/|An ninh mạng
TECH|Data|/ˈdeɪ.tə/|Dữ liệu
TECH|Database|/ˈdeɪtəbeɪs/|Cơ sở dữ liệu
TECH|Download|/ˈdaʊn.loʊd/|Tải xuống
TECH|Email|/ˈiː.meɪl/|Thư điện tử
TECH|Encryption|/ɪnˈkrɪp.ʃən/|Mã hóa
TECH|Firewall|/ˈfaɪr.wɔːl/|Tường lửa
TECH|Hardware|/ˈhɑːrd.wer/|Phần cứng
TECH|Internet|/ˈɪn.tər.net/|Mạng internet
TECH|Keyboard|/ˈkiː.bɔːrd/|Bàn phím
TECH|Malware|/ˈmæl.wer/|Phần mềm độc hại
TECH|Monitor|/ˈmɑː.nɪ.tər/|Màn hình
TECH|Network|/ˈnetwɜːk/|Mạng lưới
TECH|Password|/ˈpæs.wɝːd/|Mật khẩu
TECH|Processor|/ˈprəʊsesə(r)/|Bộ xử lý
TECH|Router|/ˈraʊ.tər/|Bộ định tuyến
TECH|Search|/sɜːtʃ/|Tìm kiếm
TECH|Software|/ˈsɒftweə(r)/|Phần mềm
TECH|Streaming|/ˈstriː.mɪŋ/|Phát trực tuyến
TECH|Application|/ˌæplɪˈkeɪʃn/|Ứng dụng
TECH|Server|/ˈsɜːvə(r)/|Máy chủ
TECH|Artificial intelligence|/ˌɑːtɪfɪʃl ɪnˈtelɪdʒəns/|Trí tuệ nhân tạo (AI)
HEALTH|Allergy|/ˈæl.ər.dʒi/|Dị ứng
HEALTH|Ambulance|/ˈæm.bjə.ləns/|Xe cứu thương
HEALTH|Bandage|/ˈbæn.dɪdʒ/|Băng gạc
HEALTH|Cough|/kɔːf/|Ho
HEALTH|Dentist|/ˈden.tɪst/|Nha sĩ
HEALTH|Diagnosis|/ˌdaɪ.əɡˈnoʊ.sɪs/|Sự chẩn đoán
HEALTH|Diet|/ˈdaɪ.ət/|Chế độ ăn
HEALTH|Disease|/dɪˈziːz/|Bệnh tật
HEALTH|Emergency|/ɪˈmɝː.dʒən.si/|Trường hợp khẩn cấp
HEALTH|Exercise|/ˈek.sər.saɪz/|Tập thể dục
HEALTH|Fever|/ˈfiːvər/|Sốt
HEALTH|Headache|/ˈhed.eɪk/|Đau đầu
HEALTH|Hospital|/ˈhɑː.spɪ.təl/|Bệnh viện
HEALTH|Infection|/ɪnˈfek.ʃən/|Nhiễm trùng
HEALTH|Injury|/ˈɪn.dʒər.i/|Vết thương
HEALTH|Medicine|/ˈmed.ɪ.sən/|Thuốc
HEALTH|Pain|/peɪn/|Cơn đau
HEALTH|Pharmacy|/ˈfɑːr.mə.si/|Hiệu thuốc
HEALTH|Prescription|/prɪˈskrɪp.ʃən/|Đơn thuốc
HEALTH|Surgery|/ˈsɜːdʒəri/|Phẫu thuật
HEALTH|Symptom|/ˈsɪmp.təm/|Triệu chứng
HEALTH|Vaccine|/vækˈsiːn/|Vắc-xin
PHONE_MAIL|Phone|/fəʊn/|Điện thoại
PHONE_MAIL|Smartphone|/ˈsmɑːtfəʊn/|Điện thoại thông minh
PHONE_MAIL|Mobile phone|/ˈməʊbaɪl fəʊn/|Điện thoại di động
PHONE_MAIL|Landline|/ˈlændlaɪn/|Điện thoại bàn
PHONE_MAIL|Dial|/daɪəl/|Quay số, bấm số
PHONE_MAIL|Call|/kɔːl/|Gọi điện
PHONE_MAIL|Text|/tekst/|Nhắn tin
PHONE_MAIL|Message|/ˈmesɪdʒ/|Tin nhắn
PHONE_MAIL|Voicemail|/ˈvɔɪsmeɪl/|Thư thoại
PHONE_MAIL|Receiver|/rɪˈsiːvə(r)/|Ống nghe điện thoại
PHONE_MAIL|Hang up|/hæŋ ʌp/|Cúp máy
PHONE_MAIL|Ringtone|/ˈrɪŋtəʊn/|Nhạc chuông
PHONE_MAIL|Signal|/ˈsɪɡnəl/|Tín hiệu
PHONE_MAIL|Coverage|/ˈkʌvərɪdʒ/|Vùng phủ sóng
PHONE_MAIL|Battery|/ˈbætəri/|Pin
PHONE_MAIL|Charger|/ˈtʃɑːdʒə(r)/|Bộ sạc
PHONE_MAIL|Inbox|/ˈɪnbɒks/|Hộp thư đến
PHONE_MAIL|Outbox|/ˈaʊtbɒks/|Hộp thư đi
PHONE_MAIL|Attachment|/əˈtætʃmənt/|Tệp đính kèm
PHONE_MAIL|Send|/send/|Gửi
PHONE_MAIL|Receive|/rɪˈsiːv/|Nhận
PHONE_MAIL|Spam|/spæm/|Thư rác
PHONE_MAIL|Reply|/rɪˈplaɪ/|Trả lời
PHONE_MAIL|Forward|/ˈfɔːwəd/|Chuyển tiếp
PHONE_MAIL|Postage|/ˈpəʊstɪdʒ/|Cước phí bưu điện
PHONE_MAIL|Envelope|/ˈenvələʊp/|Phong bì
PHONE_MAIL|Stamp|/stæmp/|Tem thư
PHONE_MAIL|Mailbox|/ˈmeɪlbɒks/|Hộp thư
MEDIA|Anchor|/ˈæŋ.kər/|Người dẫn chương trình
MEDIA|Article|/ˈɑːr.tɪ.kəl/|Bài báo
MEDIA|Broadcast|/ˈbrɔːd.kæst/|Phát sóng
MEDIA|Bulletin|/ˈbʊl.ə.tɪn/|Bản tin
MEDIA|Byline|/ˈbaɪ.laɪn/|Dòng chữ ghi tên tác giả
MEDIA|Cable|/ˈkeɪ.bəl/|Truyền hình cáp
MEDIA|Column|/ˈkɑː.ləm/|Chuyên mục
MEDIA|Commercial|/kəˈmɝː.ʃəl/|Quảng cáo
MEDIA|Correspondent|/ˌkɔːr.əˈspɑːn.dənt/|Phóng viên
MEDIA|Documentary|/ˌdɑː.kjəˈmen.tər.i/|Phim tài liệu
MEDIA|Editor|/ˈed.ɪ.tər/|Biên tập viên
MEDIA|Exclusive|/ɪkˈskluː.sɪv/|Tin độc quyền
MEDIA|Feature|/ˈfiː.tʃər/|Bài đặc biệt
MEDIA|Headline|/ˈhed.laɪn/|Tiêu đề
MEDIA|Interview|/ˈɪn.tər.vjuː/|Phỏng vấn
MEDIA|Live|/laɪv/|Trực tiếp
MEDIA|Media|/ˈmiː.di.ə/|Truyền thông
MEDIA|Newspaper|/ˈnjuːzˌpeɪ.pər/|Báo chí
MEDIA|Ratings|/ˈreɪ.tɪŋz/|Tỷ lệ người xem
MEDIA|Reporter|/rɪˈpɔːr.tər/|Phóng viên
MEDIA|Segment|/ˈseɡ.mənt/|Phần chương trình
MEDIA|Source|/sɔːrs/|Nguồn tin
MEDIA|Studio|/ˈstuː.di.oʊ/|Trường quay
MEDIA|Tabloid|/ˈtæb.lɔɪd/|Báo lá cải
MEDIA|Telecast|/ˈtel.ɪ.kæst/|Chương trình truyền hình
    """.trimIndent()

    fun buildMergedWords(baseWords: List<WordItem>): List<WordItem> {
        val result = baseWords.toMutableList()
        val seen = baseWords.map { it.english.lowercase() }.toMutableSet()
        for (line in rawData.lineSequence()) {
            val parts = line.split("|")
            if (parts.size != 4) continue
            val topicName = parts[0].trim()
            val rawEn = parts[1].trim()
            val ipa = parts[2].trim()
            val vi = parts[3].trim()
            val key = rawEn.lowercase()
            if (!seen.add(key)) continue

            val topic = runCatching { Topic.valueOf(topicName) }.getOrDefault(Topic.OBJECTS)
            val isPhrase = rawEn.contains(' ') || rawEn.contains('-')
            val diff = when {
                !isPhrase && rawEn.length <= 4 -> DifficultyLevel.EASY
                !isPhrase && rawEn.length <= 7 -> DifficultyLevel.MEDIUM
                else -> DifficultyLevel.HARD
            }
            val cleanId = key.replace(Regex("[^a-z0-9]+"), "_").trim('_')
            result.add(
                WordItem(
                    id = "_",
                    english = rawEn.uppercase(),
                    vietnamese = vi,
                    ipa = ipa,
                    emoji = topic.emoji,
                    topic = topic,
                    difficulty = diff
                )
            )
        }
        return result
    }
}