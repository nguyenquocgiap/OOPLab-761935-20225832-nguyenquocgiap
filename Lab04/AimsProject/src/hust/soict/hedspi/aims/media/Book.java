package hust.soict.hedspi.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media {
    private List<String> authors = new ArrayList<String>(); // Chỉ còn giữ lại thuộc tính riêng

    public Book() {
        // Constructor mặc định
    }
    // Constructor có tham số
    public Book(String title, String category, float cost) {

        super(title, category, cost);
    }

    public void addAuthor(String authorName) {
        if (!authors.contains(authorName)) {
            authors.add(authorName);
            System.out.println("The author '" + authorName + "' has been added.");
        } else {
            System.out.println("The author '" + authorName + "' is already in the list.");
        }
    }

    public void removeAuthor(String authorName) {
        if (authors.contains(authorName)) {
            authors.remove(authorName);
            System.out.println("The author '" + authorName + "' has been removed.");
        } else {
            System.out.println("The author '" + authorName + "' is not in the list.");
        }
    }
 // Phương thức toString để in thông tin Sách
    @Override
    public String toString() {
        return "Book - [" + this.getTitle() + "] - [" + this.getCategory() + "] - [" + this.getCost() + "] $";
    }
}