package hust.soict.hedspi.test.cart;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {
        // Tạo một giỏ hàng mới
        Cart cart = new Cart();

        // 1. Tạo một cái đĩa DVD
        DigitalVideoDisc dvd = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        cart.addMedia(dvd); // Dùng addMedia thay vì addDigitalVideoDisc

        // 2. Tạo một cuốn sách
        Book book = new Book();
        book.setTitle("Harry Potter");
        book.setCategory("Fantasy");
        book.setCost(20.5f);
        book.addAuthor("J.K. Rowling");
        cart.addMedia(book); // Giỏ hàng vẫn nhận Sách ngon lành!

        // 3. Tạo một cái đĩa CD
        CompactDisc cd = new CompactDisc("Greatest Hits", "Music", "Various", 15.0f, "Michael Jackson");
        cart.addMedia(cd); // Giỏ hàng cũng nhận luôn đĩa CD!

        // Test phương thức in hóa đơn (print)
        System.out.println("\n--- CHI TIẾT GIỎ HÀNG ---");
        cart.print();

        // Test phương thức tìm kiếm
        System.out.println("\n--- TÌM KIẾM ---");
        cart.searchByTitle("Harry Potter");
    }
}