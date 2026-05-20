package hust.soict.hedspi.aims.screen.manager;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfTitle, tfCategory, tfCost;

    public AddBookToStoreScreen(Store store) {
        // Gọi constructor của lớp cha để khởi tạo giao diện chung
        super(store); 
        setTitle("Add Book to Store");

        
        centerPanel.add(new JLabel("Title: "));
        tfTitle = new JTextField(10);
        centerPanel.add(tfTitle);

        centerPanel.add(new JLabel("Category: "));
        tfCategory = new JTextField(10);
        centerPanel.add(tfCategory);

        centerPanel.add(new JLabel("Cost: "));
        tfCost = new JTextField(10);
        centerPanel.add(tfCost);
        
        // Cập nhật lại giao diện để hiển thị các thành phần mới thêm
        centerPanel.revalidate(); 
    }

    @Override
    protected void addItem() {
        
        String title = tfTitle.getText();
        String category = tfCategory.getText();
        float cost = Float.parseFloat(tfCost.getText());

        // Khởi tạo đối tượng Book mới
        Book book = new Book(title,category,cost);
        
      
        store.addMedia(book);
        
      
        JOptionPane.showMessageDialog(this, "Book added successfully!");
        
        // Xóa trắng các ô nhập liệu để người dùng có thể nhập tiếp
        tfTitle.setText("");
        tfCategory.setText("");
        tfCost.setText("");
    }
}