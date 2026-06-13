package hust.soict.hedspi.aims.cart;

import java.util.ArrayList;
import hust.soict.hedspi.aims.media.Media;
import java.util.Collections;
public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    // Chuyển từ mảng DigitalVideoDisc sang ArrayList chứa Media
    private ArrayList<Media> itemsOrdered = new ArrayList<Media>();

    // Phương thức thêm Media vào giỏ
    public void addMedia(Media media) {
        if (itemsOrdered.size() < MAX_NUMBERS_ORDERED) {
            if (!itemsOrdered.contains(media)) {
                itemsOrdered.add(media);
                System.out.println("The item '" + media.getTitle() + "' has been added.");
            } else {
                System.out.println("The item '" + media.getTitle() + "' is already in the cart.");
            }
        } else {
            System.out.println("The cart is full.");
        }
    }

    // Phương thức xóa Media khỏi giỏ
    public void removeMedia(Media media) {
        if (itemsOrdered.contains(media)) {
            itemsOrdered.remove(media);
            System.out.println("The item '" + media.getTitle() + "' has been removed.");
        } else {
            System.out.println("The item '" + media.getTitle() + "' is not in the cart.");
        }
    }

    // Tính tổng tiền
    public float totalCost() {
        float total = 0;
        for (Media media : itemsOrdered) {
            total += media.getCost();
        }
        return total;
    }

    // In hóa đơn
    public void print() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i).toString());
        }
        System.out.println("Total cost: " + this.totalCost() + " $");
        System.out.println("***************************************************");
    }

    // Tìm kiếm theo ID
    public void searchById(int id) {
        boolean found = false;
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                System.out.println("Result: " + media.toString());
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No match found for ID: " + id);
        }
    }

    // Tìm kiếm theo Title
    public void searchByTitle(String title) {
        boolean found = false;
        for (Media media : itemsOrdered) {
            // Chuyển cả 2 về chữ thường để so sánh tương đối
            if (media.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println("Result: " + media.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No match found for title: " + title);
        }
    }
 // Sắp xếp giỏ hàng theo Tiêu đề rồi đến Giá
    public void sortByTitleCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
        System.out.println("Cart has been sorted by Title then Cost.");
    }

    // Sắp xếp giỏ hàng theo Giá rồi đến Tiêu đề
    public void sortByCostTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
        System.out.println("Cart has been sorted by Cost then Title.");
    }
 // Thêm Getter để lấy danh sách đồ trong giỏ ra xử lý
    public ArrayList<Media> getItemsOrdered() {
        return itemsOrdered;
    }
}