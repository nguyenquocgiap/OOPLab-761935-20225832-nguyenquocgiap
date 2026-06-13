package hust.soict.hedspi.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.store.Store;

public class StoreManagerScreen extends JFrame {
    private Store store; // [cite: 413]

    public StoreManagerScreen(Store store) { // [cite: 489]
        this.store = store; // [cite: 490]
        Container cp = getContentPane(); // [cite: 491]
        cp.setLayout(new BorderLayout()); // [cite: 492]
        
        cp.add(createNorth(), BorderLayout.NORTH); // [cite: 493]
        cp.add(createCenter(), BorderLayout.CENTER); // [cite: 493]
        
        setTitle("Store"); // [cite: 494]
        setSize(1024, 768); // [cite: 495]
        setLocationRelativeTo(null); // [cite: 496]
        setVisible(true); // [cite: 496]
    }

    JPanel createNorth() { // [cite: 416]
        JPanel north = new JPanel(); // [cite: 417]
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS)); // [cite: 418]
        north.add(createMenuBar()); // [cite: 419]
        north.add(createHeader()); // [cite: 420]
        return north; // [cite: 421]
    }

    JMenuBar createMenuBar() { // [cite: 425]
        JMenu menu = new JMenu("Options"); // [cite: 426]
        menu.add(new JMenuItem("View store")); // [cite: 427]
        
        JMenu smUpdateStore = new JMenu("Update Store"); // [cite: 428]
        smUpdateStore.add(new JMenuItem("Add Book")); // [cite: 428]
        smUpdateStore.add(new JMenuItem("Add CD")); // [cite: 428]
        smUpdateStore.add(new JMenuItem("Add DVD")); // [cite: 428]
        menu.add(smUpdateStore); // [cite: 428]
        
        JMenuBar menuBar = new JMenuBar(); // [cite: 429]
        menuBar.setLayout(new FlowLayout(FlowLayout.LEFT)); // [cite: 430]
        menuBar.add(menu); // [cite: 430]
        return menuBar; // [cite: 431]
    }

    JPanel createHeader() { // [cite: 444]
        JPanel header = new JPanel(); // [cite: 446]
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS)); // [cite: 447]
        
        JLabel title = new JLabel("AIMS"); // [cite: 448]
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 50)); // [cite: 449]
        title.setForeground(Color.CYAN); // [cite: 449]
        
        header.add(Box.createRigidArea(new Dimension(10, 10))); // [cite: 450]
        header.add(title); // [cite: 450]
        header.add(Box.createHorizontalGlue()); // [cite: 451]
        header.add(Box.createRigidArea(new Dimension(10, 10))); // [cite: 452]
        return header; // [cite: 453]
    }

    JPanel createCenter() { // [cite: 456]
        JPanel center = new JPanel(); // [cite: 456]
        center.setLayout(new GridLayout(3, 3, 2, 2)); // [cite: 456]
        
        ArrayList<Media> mediaInStore = store.getItemsInStore(); // [cite: 456]
      
        for (int i = 0; i < mediaInStore.size(); i++) { // [cite: 456]
            MediaStore cell = new MediaStore(mediaInStore.get(i)); // [cite: 456]
            center.add(cell); // [cite: 456]
        }
        return center; // [cite: 456]
    }

    public static void main(String[] args) { // [cite: 500]
        Store store = new Store();
     // Thêm một số dữ liệu mẫu để test giao diện
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        store.addMedia(dvd1);
        
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        store.addMedia(dvd2);
        
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladin", "Animation", 18.99f);
        store.addMedia(dvd3);
        new StoreManagerScreen(store);
    }
}