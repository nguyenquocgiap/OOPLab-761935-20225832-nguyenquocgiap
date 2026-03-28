import java.util.Scanner;

public class EquationSolver226 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- GIAI PHUONG TRANH ---");
        System.out.println("1. Phuong trinh bac nhat 1 an (ax + b = 0)");
        System.out.println("2. He phuong trinh bac nhat 2 an");
        System.out.println("3. Phuong trinh bac hai 1 an (ax^2 + bx + c = 0)");
        System.out.print("Vui long chon loai phuong trinh (1-3): ");
        
        int choice = scanner.nextInt();
        
        if (choice == 1) {
            // 1. Phương trình bậc nhất 1 ẩn
            System.out.print("Nhap he so a: ");
            double a = scanner.nextDouble();
            System.out.print("Nhap he so b: ");
            double b = scanner.nextDouble();
            
            if (a == 0) {
                if (b == 0) System.out.println("Phuong trinh co vo so nghiem.");
                else System.out.println("Phuong trinh vo nghiem.");
            } else {
                System.out.println("Nghiem cua phuong trinh la: x = " + (-b / a));
            }
            
        } else if (choice == 2) {
            // 2. Hệ phương trình bậc nhất 2 ẩn (Dùng định thức Cramer)
            System.out.println("He PT co dang:");
            System.out.println("a11*x1 + a12*x2 = b1");
            System.out.println("a21*x1 + a22*x2 = b2");
            
            System.out.print("Nhap a11, a12, b1 (cach nhau boi dau cach): ");
            double a11 = scanner.nextDouble(); 
            double a12 = scanner.nextDouble(); 
            double b1 = scanner.nextDouble();
            
            System.out.print("Nhap a21, a22, b2 (cach nhau boi dau cach): ");
            double a21 = scanner.nextDouble(); 
            double a22 = scanner.nextDouble(); 
            double b2 = scanner.nextDouble();
            
            double D = a11 * a22 - a21 * a12;
            double D1 = b1 * a22 - b2 * a12;
            double D2 = a11 * b2 - a21 * b1;
            
            if (D == 0) {
                if (D1 == 0 && D2 == 0) System.out.println("He phuong trinh co vo so nghiem.");
                else System.out.println("He phuong trinh vo nghiem.");
            } else {
                System.out.println("Nghiem cua he la:");
                System.out.println("x1 = " + (D1 / D));
                System.out.println("x2 = " + (D2 / D));
            }
            
        } else if (choice == 3) {
            // 3. Phương trình bậc hai 1 ẩn
            System.out.print("Nhap he so a, b, c (cach nhau boi dau cach): ");
            double a = scanner.nextDouble();
            double b = scanner.nextDouble();
            double c = scanner.nextDouble();
            
            if (a == 0) {
                System.out.println("Day la phuong trinh bac nhat, khong phai bac 2.");
            } else {
                double delta = b * b - 4 * a * c;
                if (delta < 0) {
                    System.out.println("Phuong trinh vo nghiem thuc.");
                } else if (delta == 0) {
                    System.out.println("Phuong trinh co nghiem kep: x = " + (-b / (2 * a)));
                } else {
                    System.out.println("Phuong trinh co 2 nghiem phan biet:");
                    System.out.println("x1 = " + ((-b + Math.sqrt(delta)) / (2 * a)));
                    System.out.println("x2 = " + ((-b - Math.sqrt(delta)) / (2 * a)));
                }
            }
        } else {
            System.out.println("Lua chon khong hop le.");
        }
        
        scanner.close();
    }
}