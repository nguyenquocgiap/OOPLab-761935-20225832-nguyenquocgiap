package hust.soict.hedspi.aims.screen.manager;

import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.store.Store;
import javax.swing.*;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfTitle, tfCategory, tfDirector, tfArtist, tfCost;

    public AddCompactDiscToStoreScreen(Store store) {
        super(store);
        setTitle("Add CD to Store");

        centerPanel.add(new JLabel("Title: "));
        tfTitle = new JTextField(10);
        centerPanel.add(tfTitle);

        centerPanel.add(new JLabel("Category: "));
        tfCategory = new JTextField(10);
        centerPanel.add(tfCategory);

        centerPanel.add(new JLabel("Director: "));
        tfDirector = new JTextField(10);
        centerPanel.add(tfDirector);
        
        centerPanel.add(new JLabel("Artist: "));
        tfArtist = new JTextField(10);
        centerPanel.add(tfArtist);

        centerPanel.add(new JLabel("Cost: "));
        tfCost = new JTextField(10);
        centerPanel.add(tfCost);
        
        centerPanel.revalidate();
    }

    @Override
    protected void addItem() {
        String title = tfTitle.getText();
        String category = tfCategory.getText();
        String director = tfDirector.getText();
        String artist = tfArtist.getText();
        float cost = Float.parseFloat(tfCost.getText());

        // Khởi tạo đối tượng CD mới. 
        // Lưu ý: Hãy đảm bảo thứ tự các tham số truyền vào khớp với constructor trong file CompactDisc.java của bạn
        CompactDisc cd = new CompactDisc(title, category, director, cost, artist);
        
        store.addMedia(cd);
        
        JOptionPane.showMessageDialog(this, "CD added successfully!");
        tfTitle.setText("");
        tfCategory.setText("");
        tfDirector.setText("");
        tfArtist.setText("");
        tfCost.setText("");
    }
}