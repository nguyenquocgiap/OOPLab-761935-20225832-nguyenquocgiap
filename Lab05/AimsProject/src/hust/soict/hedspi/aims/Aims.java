package hust.soict.hedspi.aims;

import java.util.Scanner;
import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.store.Store;
import hust.soict.hedspi.aims.media.*;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
    	// Nhập sẵn vài món đồ vào kho để test
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f));
        store.addMedia(new DigitalVideoDisc("Aladin", "Animation", 18.99f));
        showMenu();
    }

    // 1. Menu chính của chương trình
    public static void showMenu() {
        int choice;
        do {
            System.out.println("AIMS: ");
            System.out.println("--------------------------------");
            System.out.println("1. View store");
            System.out.println("2. Update store");
            System.out.println("3. See current cart");
            System.out.println("0. Exit");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: 0-1-2-3: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ dòng trống

            switch (choice) {
                case 1: // In ra danh sách các mặt hàng đang có trong kho
                    System.out.println("\n--- CỬA HÀNG HIỆN CÓ ---");
                    for (Media m : store.getItemsInStore()) {
                        System.out.println(m.toString());
                    }
                    System.out.println("------------------------\n");
                    storeMenu(); 
                    break;
                case 2: updateStore(); break;
                case 3: cartMenu(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

    // 2. Menu khi người dùng vào Store
    public static void storeMenu() {
    	
    	int choice;
        do {
            System.out.println("\nStore Menu: ");
            System.out.println("--------------------------------");
            System.out.println("1. See a media's details");
            System.out.println("2. Add a media to cart");
            System.out.println("3. Play a media");
            System.out.println("4. See current cart");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: 0-1-2-3-4: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ dòng trống

            switch (choice) {
                case 1: // Xem chi tiết
                    System.out.print("Enter the title of the media: ");
                    String title1 = scanner.nextLine();
                    boolean found1 = false;
                    for (Media m : store.getItemsInStore()) {
                        if (m.getTitle().equalsIgnoreCase(title1)) {
                            System.out.println("Result: " + m.toString());
                            found1 = true;
                            mediaDetailsMenu(m); // Gọi menu phụ thao tác với món đồ này
                            break;
                        }
                    }
                    if (!found1) System.out.println("Media not found!");
                    break;

                case 2: // Thêm vào giỏ
                    System.out.print("Enter the title to add to cart: ");
                    String title2 = scanner.nextLine();
                    boolean found2 = false;
                    for (Media m : store.getItemsInStore()) {
                        if (m.getTitle().equalsIgnoreCase(title2)) {
                            cart.addMedia(m);
                            found2 = true;
                            break;
                        }
                    }
                    if (!found2) System.out.println("Media not found!");
                    break;

                case 3: // Phát Media (Play)
                    System.out.print("Enter the title to play: ");
                    String title3 = scanner.nextLine();
                    boolean found3 = false;
                    for (Media m : store.getItemsInStore()) {
                        if (m.getTitle().equalsIgnoreCase(title3)) {
                            // Kiểm tra xem món đồ có implements Playable không (VD: Sách thì không)
                            if (m instanceof Playable) {
                                ((Playable) m).play(); // Ép kiểu về Playable để chạy hàm play()
                            } else {
                                System.out.println("This media cannot be played!");
                            }
                            found3 = true;
                            break;
                        }
                    }
                    if (!found3) System.out.println("Media not found!");
                    break;

                case 4: 
                    cartMenu(); 
                    break;
                case 0: 
                    break;
                default: 
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }
 // --- MENU PHỤ KHI XEM CHI TIẾT 1 MÓN ĐỒ ---
    public static void mediaDetailsMenu(Media media) {
        int choice;
        do {
            System.out.println("\nOptions: ");
            System.out.println("--------------------------------");
            System.out.println("1. Add to cart");
            // Chỉ hiển thị tùy chọn Play nếu mặt hàng đó là CD hoặc DVD
            if (media instanceof Playable) {
                System.out.println("2. Play");
            }
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    cart.addMedia(media);
                    break;
                case 2:
                    if (media instanceof Playable) {
                        ((Playable) media).play();
                    } else {
                        System.out.println("This media cannot be played!");
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
    // 3. Menu quản lý Giỏ hàng
    public static void cartMenu() {
    	int choice;
        do {
            System.out.println("\nCart Menu: ");
            System.out.println("--------------------------------");
            System.out.println("1. Filter medias in cart");
            System.out.println("2. Sort medias in cart");
            System.out.println("3. Remove media from cart");
            System.out.println("4. Play a media");
            System.out.println("5. Place order");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.print("Please choose a number: 0-1-2-3-4-5: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ dòng trống

            switch (choice) {
                case 1: // Lọc sản phẩm (Filter)
                    System.out.println("1. Filter by ID");
                    System.out.println("2. Filter by Title");
                    System.out.print("Choose filter option: ");
                    int filterOption = scanner.nextInt();
                    scanner.nextLine();
                    if (filterOption == 1) {
                        System.out.print("Enter ID to filter: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        cart.searchById(id);
                    } else if (filterOption == 2) {
                        System.out.print("Enter Title to filter: ");
                        String title = scanner.nextLine();
                        cart.searchByTitle(title);
                    }
                    break;

                case 2: // Sắp xếp (Sort)
                    System.out.println("1. Sort by Title then Cost");
                    System.out.println("2. Sort by Cost then Title");
                    System.out.print("Choose sort option: ");
                    int sortOption = scanner.nextInt();
                    scanner.nextLine();
                    if (sortOption == 1) {
                        cart.sortByTitleCost();
                        cart.print(); // In ra giỏ hàng sau khi sắp xếp
                    } else if (sortOption == 2) {
                        cart.sortByCostTitle();
                        cart.print();
                    }
                    break;

                case 3: // Xóa khỏi giỏ hàng
                    System.out.print("Enter the title of the media to remove: ");
                    String removeTitle = scanner.nextLine();
                    Media mediaToRemove = null;
                    for (Media m : cart.getItemsOrdered()) {
                        if (m.getTitle().equalsIgnoreCase(removeTitle)) {
                            mediaToRemove = m;
                            break;
                        }
                    }
                    if (mediaToRemove != null) {
                        cart.removeMedia(mediaToRemove);
                    } else {
                        System.out.println("Media not found in cart!");
                    }
                    break;

                case 4: // Play Media trong giỏ
                    System.out.print("Enter the title of the media to play: ");
                    String playTitle = scanner.nextLine();
                    boolean foundPlay = false;
                    for (Media m : cart.getItemsOrdered()) {
                        if (m.getTitle().equalsIgnoreCase(playTitle)) {
                            if (m instanceof Playable) {
                                ((Playable) m).play();
                            } else {
                                System.out.println("This media cannot be played!");
                            }
                            foundPlay = true;
                            break;
                        }
                    }
                    if (!foundPlay) System.out.println("Media not found in cart!");
                    break;

                case 5: // Đặt hàng (Place order)
                    System.out.println("An order has been created. The cart is now empty.");
                    cart = new Cart(); // Tạo giỏ hàng mới (xóa sạch đồ cũ)
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

    public static void updateStore() {
        System.out.println("Feature: Add/Remove media from Store (Under construction)");
    }
    
}