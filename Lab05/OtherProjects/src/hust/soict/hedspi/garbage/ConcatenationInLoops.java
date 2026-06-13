package hust.soict.hedspi.garbage;

import java.util.Random;

public class ConcatenationInLoops {
    public static void main(String[] args) {
        Random r = new Random(123); // [cite: 891]
        
        // Cách 1: Nối chuỗi bằng toán tử + (String)
        long start = System.currentTimeMillis(); // [cite: 892]
        String s = ""; // [cite: 893]
        for (int i = 0; i < 65536; i++) { // [cite: 894]
            s += r.nextInt(2); // [cite: 895]
        }
        System.out.println("Thời gian dùng String +: " + (System.currentTimeMillis() - start) + " ms"); // [cite: 896]
        
        // Cách 2: Nối chuỗi bằng StringBuilder
        r = new Random(123); // [cite: 918]
        start = System.currentTimeMillis(); // [cite: 919]
        StringBuilder sb = new StringBuilder(); // [cite: 920]
        for (int i = 0; i < 65536; i++) { // [cite: 921]
            sb.append(r.nextInt(2)); // [cite: 922]
        }
        s = sb.toString(); // [cite: 923]
        System.out.println("Thời gian dùng StringBuilder: " + (System.currentTimeMillis() - start) + " ms"); // [cite: 924]
    }
}