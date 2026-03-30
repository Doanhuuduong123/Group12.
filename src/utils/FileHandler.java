package utils;

import java.io.*;

public class FileHandler {
    private static final String FILE_NAME = "highscore.dat";

    public static void saveHighscore(int score) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(FILE_NAME))) {
            dos.writeInt(score);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int loadHighscore() {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(FILE_NAME))) {
            return dis.readInt();
        } catch (IOException e) {
            return 0;
        }
    }
}