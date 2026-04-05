public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private DigitalVideoDisc itemsOrdered[] = new DigitalVideoDisc[MAX_NUMBERS_ORDERED];
    private int qtyOrdered = 0; // Biến theo dõi số lượng đĩa hiện có trong giỏ

    // 1. Phương thức thêm đĩa vào giỏ hàng
    public void addDigitalVideoDisc(DigitalVideoDisc disc) {
        if (qtyOrdered < MAX_NUMBERS_ORDERED) {
            itemsOrdered[qtyOrdered] = disc;
            qtyOrdered++;
            System.out.println("The disc has been added");
        } else {
            System.out.println("The cart is almost full");
        }
    }

    // 2. Phương thức xóa đĩa khỏi giỏ hàng
    public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
        boolean found = false;
        for (int i = 0; i < qtyOrdered; i++) {
            // Nếu tìm thấy đĩa cần xóa
            if (itemsOrdered[i] == disc) { 
                found = true;
                // Dịch chuyển các phần tử phía sau lên trước 1 bậc để lấp chỗ trống
                for (int j = i; j < qtyOrdered - 1; j++) {
                    itemsOrdered[j] = itemsOrdered[j + 1];
                }
                itemsOrdered[qtyOrdered - 1] = null; // Xóa tham chiếu ở vị trí cuối cùng
                qtyOrdered--; // Giảm số lượng đĩa đi 1
                System.out.println("The disc has been removed");
                break; // Thoát vòng lặp sau khi xóa xong
            }
        }
        if (!found) {
            System.out.println("The disc is not in the cart");
        }
    }

    // 3. Phương thức tính tổng tiền giỏ hàng
    public float totalCost() {
        float total = 0;
        for (int i = 0; i < qtyOrdered; i++) {
            total += itemsOrdered[i].getCost();
        }
        return total;
    } 
    
    // 4. Phương thức in danh sách giỏ hàng
    public void print() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        for (int i = 0; i < qtyOrdered; i++) {
            System.out.println(itemsOrdered[i].getTitle() + " " + (i + 1) + " " + itemsOrdered[i].getCost());
        }
        System.out.println("***************************************************");
    }
    
} 