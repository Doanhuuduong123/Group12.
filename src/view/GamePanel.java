package view;

import controller.GameController;
import model.Point;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class GamePanel extends JPanel {
    private GameController controller;
    private final int TILE_SIZE = 30; // Kích thước mỗi ô lưới

    public GamePanel(GameController controller) {
        this.controller = controller;
        this.setPreferredSize(new Dimension(600, 600)); // 20 ô * 30 pixel = 600
        this.setBackground(new Color(30, 30, 30));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        // Bật khử răng cưa cho mượt
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // --- 1. VẼ NỀN DẠNG LƯỚI CARO (20x20) ---
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if ((i + j) % 2 == 0) {
                    g2d.setColor(new Color(35, 35, 35)); // Ô tối
                } else {
                    g2d.setColor(new Color(40, 40, 40)); // Ô sáng
                }
                g2d.fillRect(i * TILE_SIZE, j * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }
        }

        // --- 2. VẼ MÀN HÌNH CHỜ ---
        if (!controller.isStarted()) {
            drawOverlay(g2d, "SNAKE GAME", "Press ENTER to Start");
            return;
        }

        // --- 3. VẼ CHƯỚNG NGẠI VẬT (MỚI) ---
        // Chúng ta vẽ vật cản màu xám đá với các góc hơi bo nhẹ
        g2d.setColor(new Color(127, 140, 141)); 
        for (Point ob : controller.getObstacles()) {
            g2d.fill(new RoundRectangle2D.Double(
                ob.getX() * TILE_SIZE + 2, 
                ob.getY() * TILE_SIZE + 2, 
                TILE_SIZE - 4, TILE_SIZE - 4, 6, 6));
            
            // Vẽ thêm viền đậm để nhìn giống tảng đá/vật cản hơn
            g2d.setColor(new Color(189, 195, 199));
            g2d.drawRect(ob.getX() * TILE_SIZE + 4, ob.getY() * TILE_SIZE + 4, TILE_SIZE - 8, TILE_SIZE - 8);
            g2d.setColor(new Color(127, 140, 141));
        }

        // --- 4. VẼ MỒI (Food) ---
        Point food = controller.getFood();
        g2d.setColor(new Color(231, 76, 60));
        g2d.fillOval(food.getX() * TILE_SIZE + 5, food.getY() * TILE_SIZE + 5, TILE_SIZE - 10, TILE_SIZE - 10);

        // --- 5. VẼ RẮN (Snake) ---
        for (int i = 0; i < controller.getSnake().size(); i++) {
            Point p = controller.getSnake().get(i);
            // Đầu rắn xanh sáng, thân xanh đậm
            g2d.setColor(i == 0 ? new Color(46, 204, 113) : new Color(39, 174, 96));
            g2d.fill(new RoundRectangle2D.Double(
                p.getX() * TILE_SIZE + 2, 
                p.getY() * TILE_SIZE + 2, 
                TILE_SIZE - 4, TILE_SIZE - 4, 10, 10));
        }

        // --- 6. ĐIỂM SỐ ---
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 20));
        g2d.drawString("Score: " + controller.getScore(), 20, 30);

        // --- 7. GAME OVER ---
        if (controller.isGameOver()) {
            drawOverlay(g2d, "GAME OVER", "Press R to Restart");
        }
    }

    private void drawOverlay(Graphics2D g2d, String title, String sub) {
        g2d.setColor(new Color(0, 0, 0, 180));
        g2d.fillRect(0, 0, 600, 600);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 50));
        g2d.drawString(title, 150, 280);
        g2d.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        g2d.drawString(sub, 200, 330);
    }
}