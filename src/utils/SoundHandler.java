package utils;

import javax.sound.sampled.*;
import java.net.URL;

public class SoundHandler {
    public static void playEatSound() {
        try {
            // Bạn có thể tìm một file .wav ngắn trên mạng và để vào thư mục resources
            // Nếu không có file, hàm này sẽ không báo lỗi nhờ khối try-catch
            URL url = SoundHandler.class.getResource("/resources/eat.wav");
            if (url != null) {
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(url);
                Clip clip = AudioSystem.getClip();
                clip.open(audioIn);
                clip.start();
            } else {
                // Tiếng "Beep" hệ thống nếu không tìm thấy file âm thanh
                java.awt.Toolkit.getDefaultToolkit().beep();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}