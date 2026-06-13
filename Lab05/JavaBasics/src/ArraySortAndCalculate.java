import java.util.Arrays;
import java.util.Scanner;

public class ArraySortAndCalculate {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Vui long nhap so luong phan tu cua mang: ");
        int n = keyboard.nextInt();
        
        double[] myArray = new double[n];
        
        System.out.println("Nhap cac phan tu cua mang:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phan tu thu " + (i + 1) + ": ");
            myArray[i] = keyboard.nextDouble();
        }
        
        Arrays.sort(myArray);
        
       
        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += myArray[i];
        }
        double average = sum / n;
        
        System.out.println("\nMang sau khi sap xep: " + Arrays.toString(myArray));
        System.out.println("Tong cac phan tu: " + sum);
        System.out.println("Gia tri trung binh: " + average);
        
        keyboard.close();
    }
}