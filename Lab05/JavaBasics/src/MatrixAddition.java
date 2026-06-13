import java.util.Scanner;

public class MatrixAddition {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Nhap so hang (rows) cua ma tran: ");
        int rows = keyboard.nextInt();
        System.out.print("Nhap so cot (columns) cua ma tran: ");
        int cols = keyboard.nextInt();
        
        int[][] matrix1 = new int[rows][cols];
        int[][] matrix2 = new int[rows][cols];
        int[][] sumMatrix = new int[rows][cols];
        
        System.out.println("\n--- Nhap du lieu cho Ma tran 1 ---");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Phan tu [" + i + "][" + j + "]: ");
                matrix1[i][j] = keyboard.nextInt();
            }
        }
        
        System.out.println("\n--- Nhap du lieu cho Ma tran 2 ---");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Phan tu [" + i + "][" + j + "]: ");
                matrix2[i][j] = keyboard.nextInt();
            }
        }
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sumMatrix[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        
        System.out.println("\n--- Ket qua Ma tran tong ---");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // Dùng \t (tab) để các cột cách đều và thẳng hàng nhau
                System.out.print(sumMatrix[i][j] + "\t"); 
            }
            System.out.println(); 
        }
        
        keyboard.close();
    }
}