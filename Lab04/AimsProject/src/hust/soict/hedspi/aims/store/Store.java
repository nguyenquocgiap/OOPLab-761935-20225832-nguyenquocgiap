package hust.soict.hedspi.aims.store;

import java.util.ArrayList;
import hust.soict.hedspi.aims.media.Media;

public class Store {
    // Sử dụng ArrayList để lưu trữ không giới hạn số lượng các mặt hàng Media
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public void addMedia(Media media) {
        if (!itemsInStore.contains(media)) {
            itemsInStore.add(media);
            System.out.println("The item '" + media.getTitle() + "' has been added to the store");
        } else {
            System.out.println("The item '" + media.getTitle() + "' is already in the store");
        }
    }

    public void removeMedia(Media media) {
        if (itemsInStore.contains(media)) {
            itemsInStore.remove(media);
            System.out.println("The item '" + media.getTitle() + "' has been removed from the store");
        } else {
            System.out.println("The item '" + media.getTitle() + "' is not in the store");
        }
    }
 // hÀM  để Aims.java có thể truy cập danh sách đồ trong kho
    public ArrayList<Media> getItemsInStore() {
        return itemsInStore;
        
    }
}