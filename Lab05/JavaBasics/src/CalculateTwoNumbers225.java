import javax.swing.JOptionPane;

public class CalculateTwoNumbers225 {
    public static void main(String[] args) {
        // Nhập 2 số dưới dạng chuỗi
        String strNum1 = JOptionPane.showInputDialog(null, 
                "Vui long nhap so thu nhat:", "Nhap so", JOptionPane.INFORMATION_MESSAGE);
        String strNum2 = JOptionPane.showInputDialog(null, 
                "Vui long nhap so thu hai:", "Nhap so", JOptionPane.INFORMATION_MESSAGE);
        
        // Chuyển đổi chuỗi thành số thực (double)
        double num1 = Double.parseDouble(strNum1);
        double num2 = Double.parseDouble(strNum2);
        
        // Tính toán
        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;
        
        // Xử lý riêng phép chia để tránh lỗi chia cho 0
        String quotient;
        if (num2 == 0) {
            quotient = "Khong the chia cho 0";
        } else {
            quotient = String.valueOf(num1 / num2);
        }
        
        // Gom kết quả lại thành 1 chuỗi dài
        String result = "Cac ket qua tinh toan:\n"
                      + "- Tong: " + sum + "\n"
                      + "- Hieu: " + difference + "\n"
                      + "- Tich: " + product + "\n"
                      + "- Thuong: " + quotient;
        
        // Hiển thị kết quả ra màn hình
        JOptionPane.showMessageDialog(null, result, "Ket qua", JOptionPane.INFORMATION_MESSAGE);
        
        System.exit(0);
    }
}