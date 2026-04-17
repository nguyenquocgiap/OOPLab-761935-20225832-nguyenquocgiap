package hust.soict.hedspi.garbage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class NoGarbage {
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
        
        // Sử dụng StringBuffer để không tạo ra rác trong bộ nhớ
        StringBuffer outputStringBuffer = new StringBuffer(); 
        for (byte b : inputBytes) {
            outputStringBuffer.append((char) b);
        }
        
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian đọc file (NoGarbage): " + (endTime - startTime) + " ms");
    }
}