🎓 SNAKE GAME MVC PRO - OBSTACLE MODE
Bài tập lớn cuối kỳ môn Lập trình Java - Lớp 25CNTT3

👥 Thông tin nhóm (Team Members)
STT	Họ và Tên	Mã Sinh Viên	Vai trò / Nhiệm vụ	Link GitHub Cá Nhân
1	Đoàn Hữu Dương (Nhóm trưởng)	[Điền MSV của bạn]	Code Controller, GUI, File I/O	GitHub
2	[Tên thành viên 2]	25CNTT...	Code Model, Test, Báo cáo	GitHub
3	[Tên thành viên 3]	25CNTT...	Vẽ Use-case, Sound Utils	GitHub
📝 Giới thiệu dự án (Description)
Dự án xây dựng trò chơi Rắn săn mồi (Snake Game) phiên bản nâng cấp với các thử thách về vật cản.

Ứng dụng giúp người chơi giải trí và rèn luyện kỹ năng phản xạ, đồng thời minh họa việc áp dụng mô hình kiến trúc MVC trong Java Core.

Sản phẩm dành cho cộng đồng sinh viên và những người yêu thích dòng game cổ điển.

✨ Các chức năng chính (Features)
[x] Điều khiển rắn: Di chuyển mượt mà qua các ô lưới 20x20 bằng phím mũi tên.

[x] Lưu trữ dữ liệu: Tự động lưu và tải điểm cao nhất (Highscore) thông qua File Binary (.dat).

[x] Giao diện đồ họa: Sử dụng Java Swing với kỹ thuật khử răng cưa (Antialiasing) và vẽ hình bo góc (RoundRectangle).

[x] Bắt lỗi chặt chẽ: Tự định nghĩa Custom Exception để quản lý các tình huống lỗi trong game.

[x] Chế độ vật cản: Các chướng ngại vật sinh ngẫu nhiên trên bản đồ làm tăng độ khó khi chơi.

[x] Hiệu ứng âm thanh: Tích hợp âm thanh khi rắn ăn mồi và tiếng beep hệ thống khi gặp sự cố.

💻 Công nghệ & Thư viện sử dụng (Technologies)

Ngôn ngữ: Java (JDK 17+) 


Giao diện: Java Swing, AWT (Graphics2D) 


Lưu trữ: File Binary (.dat) 


Công cụ khác: Git, GitHub, IntelliJ IDEA / Eclipse 

📂 Cấu trúc thư mục (Project Structure)
Mã nguồn được tổ chức chặt chẽ theo mô hình MVC (Model - View - Controller):

Plaintext
  📦 src
   ┣ 📂 model       # Chứa Point.java đại diện cho tọa độ thực thể
   ┣ 📂 view        # Chứa GameFrame.java và GamePanel.java xử lý hiển thị
   ┣ 📂 controller  # Chứa GameController.java xử lý logic, va chạm
   ┣ 📂 utils       # Chứa FileHandler, SoundHandler và GameException
   ┗ 📜 Main.java   # File khởi động ứng dụng [cite: 275]
🚀 Hướng dẫn cài đặt và chạy (Installation)
Clone repository này về máy:


git clone https://github.com/your-username/snake-game-mvc.git 

Cấu hình tài nguyên:

Đảm bảo file âm thanh eat.wav nằm trong thư mục src/resources/.

Chạy ứng dụng:

Mở project bằng IDE (IntelliJ/Eclipse).

Chạy file Main.java để bắt đầu trò chơi.

📸 Ảnh chụp màn hình (Screenshots)
(Dương hãy chụp ảnh màn hình lúc rắn đang chạy, lúc có vật cản và lúc báo GameOver rồi dán https://www.google.com/search?q=link vào đây nhé)

