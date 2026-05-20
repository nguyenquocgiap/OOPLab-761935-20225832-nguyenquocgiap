package hust.soict.hedspi.aims.screen.manager;

import hust.soict.hedspi.aims.store.Store;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public abstract class AddItemToStoreScreen extends JFrame {
    protected Store store;
    protected JPanel centerPanel;

    public AddItemToStoreScreen(Store store) {
        this.store = store;
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());

        cp.add(createMenuBar(), BorderLayout.NORTH);
        
        centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(0, 2, 5, 5)); // Lưới 2 cột để chứa Label và TextField
        cp.add(centerPanel, BorderLayout.CENTER);
        
        // Nút bấm chung để Add
        JButton btnAdd = new JButton("Add to Store");
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addItem();
            }
        });
        cp.add(btnAdd, BorderLayout.SOUTH);

        setTitle("Add Item");
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Phương thức trừu tượng để các lớp con tự triển khai việc lấy dữ liệu và add vào store
    protected abstract void addItem();

    JMenuBar createMenuBar() {
        JMenu menu = new JMenu("Options");
        JMenuItem viewStoreMenu = new JMenuItem("View store");
        menu.add(viewStoreMenu);
        
        // Xử lý sự kiện khi bấm "View store"
        viewStoreMenu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new StoreManagerScreen(store); // Mở lại màn hình Store [cite: 509]
                dispose(); // Đóng màn hình Add hiện tại
            }
        });

        JMenu smUpdateStore = new JMenu("Update Store");
        smUpdateStore.add(new JMenuItem("Add Book"));
        smUpdateStore.add(new JMenuItem("Add CD"));
        smUpdateStore.add(new JMenuItem("Add DVD"));
        menu.add(smUpdateStore);
        
        JMenuBar menuBar = new JMenuBar();
        menuBar.setLayout(new FlowLayout(FlowLayout.LEFT));
        menuBar.add(menu);
        return menuBar;
    }
}