package controller;

import model.Point;
import utils.FileHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameController {
    private List<Point> snake;
    private Point food;
    private List<Point> obstacles = new ArrayList<>(); 
    private int direction = 1; 
    private int score = 0;
    private boolean gameOver = false;
    private boolean isStarted = false; 

    public GameController() {
        initGame();
    }

    public void initGame() {
        snake = new ArrayList<>();
        snake.add(new Point(10, 10));
        snake.add(new Point(9, 10));
        snake.add(new Point(8, 10));
        
        // --- 1. TẠO CHƯỚNG NGẠI VẬT NGẪU NHIÊN ---
        obstacles = new ArrayList<>();
        Random r = new Random();
        int numberOfObstacles = 5; // Bạn có thể chỉnh số lượng vật cản ở đây
        
        while (obstacles.size() < numberOfObstacles) {
            Point ob = new Point(r.nextInt(20), r.nextInt(20));
            
            // Đảm bảo vật cản không sinh ra đè lên thân rắn ban đầu (x từ 8-10, y=10)
            boolean isOnSnake = false;
            for (Point p : snake) {
                if (ob.getX() == p.getX() && ob.getY() == p.getY()) {
                    isOnSnake = true;
                    break;
                }
            }
            
            if (!isOnSnake) {
                obstacles.add(ob);
            }
        }
        
        direction = 1;
        score = 0;
        gameOver = false;
        isStarted = false; 
        generateFood();
    }

    public void move() {
        // 1. Kiểm tra trạng thái game
        if (gameOver || !isStarted) return;
        
        Point head = snake.get(0);
        Point newHead = new Point(head.getX(), head.getY());

        // 2. Tính toán hướng đi
        if (direction == 0) newHead.setY(head.getY() - 1);
        else if (direction == 1) newHead.setX(head.getX() + 1);
        else if (direction == 2) newHead.setY(head.getY() + 1);
        else if (direction == 3) newHead.setX(head.getX() - 1);

        // 3. Xử lý xuyên tường
        if (newHead.getX() < 0) newHead.setX(19);
        else if (newHead.getX() >= 20) newHead.setX(0);
        if (newHead.getY() < 0) newHead.setY(19);
        else if (newHead.getY() >= 20) newHead.setY(0);

        // --- 4. KIỂM TRA VA CHẠM VẬT CẢN ---
        for (Point ob : obstacles) {
            if (newHead.getX() == ob.getX() && newHead.getY() == ob.getY()) {
                endGame();
                return;
            }
        }

        // 5. Kiểm tra va chạm thân rắn
        for (Point p : snake) {
            if (newHead.getX() == p.getX() && newHead.getY() == p.getY()) {
                endGame();
                return;
            }
        }

        // 6. Cập nhật vị trí và xử lý ăn mồi
        snake.add(0, newHead);
        if (newHead.getX() == food.getX() && newHead.getY() == food.getY()) {
            score += 10;
            utils.SoundHandler.playEatSound(); 
            generateFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    // Hàm phụ trợ để xử lý kết thúc game tránh lặp code
    private void endGame() {
        gameOver = true;
        if (score > FileHandler.loadHighscore()) {
            FileHandler.saveHighscore(score);
        }
    }

    public void generateFood() {
        Random r = new Random();
        Point newFood;
        boolean onObstacle;
        
        // Đảm bảo mồi không sinh ra đè lên vật cản
        do {
            onObstacle = false;
            newFood = new Point(r.nextInt(20), r.nextInt(20));
            for (Point ob : obstacles) {
                if (newFood.getX() == ob.getX() && newFood.getY() == ob.getY()) {
                    onObstacle = true;
                    break;
                }
            }
        } while (onObstacle);
        
        food = newFood;
    }

    // Các hàm Getter/Setter
    public void startGame() { this.isStarted = true; }
    public boolean isStarted() { return isStarted; }
    public List<Point> getSnake() { return snake; }
    public Point getFood() { return food; }
    public List<Point> getObstacles() { return obstacles; } 
    public int getScore() { return score; }
    public boolean isGameOver() { return gameOver; }
    
    public void setDirection(int d) { 
        if (Math.abs(this.direction - d) != 2) {
            this.direction = d;
        }
    }
}