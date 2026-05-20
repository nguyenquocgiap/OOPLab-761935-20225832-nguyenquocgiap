package hust.soict.hedspi.aims.screen.manager;

import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.store.Store;
import javax.swing.*;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfTitle, tfCategory, tfDirector, tfLength, tfCost;

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store);
        setTitle("Add DVD to Store");

        // Thêm các trường nhập liệu cụ thể cho DVD
        centerPanel.add(new JLabel("Title: "));
        tfTitle = new JTextField(10);
        centerPanel.add(tfTitle);

        centerPanel.add(new JLabel("Category: "));
        tfCategory = new JTextField(10);
        centerPanel.add(tfCategory);

        centerPanel.add(new JLabel("Director: "));
        tfDirector = new JTextField(10);
        centerPanel.add(tfDirector);

        centerPanel.add(new JLabel("Cost: "));
        tfCost = new JTextField(10);
        centerPanel.add(tfCost);
        
        // Cập nhật lại giao diện
        centerPanel.revalidate();
    }

    @Override
    protected void addItem() {
        // Lấy dữ liệu từ các TextField và tạo DVD mới (chưa cần validate kiểu dữ liệu [cite: 518])
        String title = tfTitle.getText();
        String category = tfCategory.getText();
        String director = tfDirector.getText();
        float cost = Float.parseFloat(tfCost.getText());

        DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, 0, cost);
        store.addMedia(dvd);
        
        JOptionPane.showMessageDialog(this, "DVD added successfully!");
        tfTitle.setText("");
        tfCategory.setText("");
        tfDirector.setText("");
        tfCost.setText("");
    }
}