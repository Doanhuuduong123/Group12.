// File: src/utils/GameException.java
package utils;
// Tự định nghĩa Custom Exception để lấy 1.0đ tiêu chí 4 
public class GameException extends Exception {
    public GameException(String message) {
        super(message);
    }
}