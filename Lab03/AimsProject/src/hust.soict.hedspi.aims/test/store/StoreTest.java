package hust.soict.hedspi.test.store;

import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.store.Store;


public class StoreTest {
    public static void main(String[] args) {
        // Khởi tạo cửa hàng
        Store store = new Store();
        
        // Tạo các đĩa DVD
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladin", "Animation", 18.99f);
        
        // Test thêm đĩa vào cửa hàng
        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);
        
        // Test xóa đĩa khỏi cửa hàng
        store.removeMedia(dvd2); // Xóa thành công
        
        // Cố tình xóa lại đĩa vừa xóa để test thông báo lỗi
        store.removeMedia(dvd2);
    }
   
}