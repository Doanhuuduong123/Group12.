package view;

import controller.GameController;
import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameFrame extends JFrame {
    private GamePanel panel;

    public GameFrame(GameController controller) {
        panel = new GamePanel(controller);
        this.add(panel);
        this.setTitle("Snake MVC Pro - Obstacle Mode");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null);
        
        // ĐẢM BẢO NHẬN PHÍM TUYỆT ĐỐI
        this.setFocusable(true); 
        this.requestFocusInWindow();
        panel.setFocusable(true); // Thêm dòng này để bổ trợ
        
        this.setVisible(true);

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP -> controller.setDirection(0);
                    case KeyEvent.VK_RIGHT -> controller.setDirection(1);
                    case KeyEvent.VK_DOWN -> controller.setDirection(2);
                    case KeyEvent.VK_LEFT -> controller.setDirection(3);
                    
                    case KeyEvent.VK_ENTER -> {
                        controller.startGame();
                        repaint(); // Vẽ lại để xóa màn hình chờ ngay lập tức
                    }
                    
                    case KeyEvent.VK_R -> {
                        if (controller.isGameOver()) {
                            controller.initGame(); // Reset rắn và tạo vật cản mới
                            repaint(); 
                        }
                    }
                }
            }
        });
    }

    public GamePanel getPanel() {
        return panel;
    }
}