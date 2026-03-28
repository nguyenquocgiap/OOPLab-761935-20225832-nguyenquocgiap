import java.util.Scanner;

public class DaysOfMonth {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String monthInput;
        int year = -1;
        int monthIndex = -1;

        // Vòng lặp kiểm tra năm hợp lệ
        while (true) {
            System.out.print("Vui long nhap nam (so nguyen khong am): ");
            if (keyboard.hasNextInt()) {
                year = keyboard.nextInt();
                if (year >= 0) {
                    break; // Thoát vòng lặp nếu năm hợp lệ
                }
            } else {
                keyboard.next(); // Xóa dữ liệu nhập sai khỏi bộ đệm
            }
            System.out.println("Nam khong hop le. Vui long nhap lai!");
        }

        // Vòng lặp kiểm tra tháng hợp lệ
        while (true) {
            System.out.print("Vui long nhap thang (Ten day du, viet tat, 3 chu cai hoac so): ");
            monthInput = keyboard.next();
            monthIndex = getMonthIndex(monthInput);
            
            if (monthIndex != -1) {
                break; // Thoát vòng lặp nếu tháng hợp lệ
            }
            System.out.println("Thang khong hop le. Vui long nhap lai!");
        }

        // Thuật toán kiểm tra năm nhuận
        boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        // Xác định số ngày trong tháng
        int days = 0;
        switch (monthIndex) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                days = 31;
                break;
            case 4: case 6: case 9: case 11:
                days = 30;
                break;
            case 2:
                days = isLeapYear ? 29 : 28;
                break;
        }

        System.out.println("Thang " + monthInput + " nam " + year + " co " + days + " ngay.");
        keyboard.close();
    }

    // Hàm phụ trợ để chuyển đổi chuỗi nhập vào thành số thứ tự của tháng
    private static int getMonthIndex(String input) {
        input = input.toLowerCase(); // Chuyển hết về chữ thường để dễ so sánh
        switch (input) {
            case "1": case "january": case "jan.": case "jan": return 1;
            case "2": case "february": case "feb.": case "feb": return 2;
            case "3": case "march": case "mar.": case "mar": return 3;
            case "4": case "april": case "apr.": case "apr": return 4;
            case "5": case "may": return 5;
            case "6": case "june": case "jun": return 6;
            case "7": case "july": case "jul": return 7;
            case "8": case "august": case "aug.": case "aug": return 8;
            case "9": case "september": case "sept.": case "sep": return 9;
            case "10": case "october": case "oct.": case "oct": return 10;
            case "11": case "november": case "nov.": case "nov": return 11;
            case "12": case "december": case "dec.": case "dec": return 12;
            default: return -1; // Trả về -1 nếu không khớp định dạng nào
        }
    }
}