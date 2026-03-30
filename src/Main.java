import controller.GameController;
import view.GameFrame;
import javax.swing.Timer;

public class Main {
    public static void main(String[] args) {
        GameController controller = new GameController();
        GameFrame frame = new GameFrame(controller);

        // Tạo Timer chạy mỗi 150ms (0.15 giây một bước đi)
        Timer timer = new Timer(250, e -> {
            if (controller.isStarted() && !controller.isGameOver()) {
                controller.move(); // Rắn di chuyển
            }
            frame.repaint(); // Vẽ lại màn hình (CỰC KỲ QUAN TRỌNG)
        });
        timer.start(); // Bắt đầu vòng lặp
    }
}