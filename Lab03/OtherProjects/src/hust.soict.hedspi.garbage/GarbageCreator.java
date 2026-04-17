package hust.soict.hedspi.garbage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class GarbageCreator {
    public static void main(String[] args) {
        String filename = "C:\\Users\\Nguyen Quoc Giap\\Downloads\\OOP-Lab03-ObjectOrientedTechniques.pdf";
        byte[] inputBytes = { 0 };
        long startTime, endTime;

        try {
            inputBytes = Files.readAllBytes(Paths.get(filename));
        } catch (IOException e) {
            e.printStackTrace();
        }

        startTime = System.currentTimeMillis();
        String outputString = "";
        
        // Sử dụng toán tử + để nối chuỗi (sẽ tạo ra rất nhiều rác)
        for (byte b : inputBytes) {
            outputString += (char) b;
        }
        
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian đọc file (Garbage): " + (endTime - startTime) + " ms");
    }
}