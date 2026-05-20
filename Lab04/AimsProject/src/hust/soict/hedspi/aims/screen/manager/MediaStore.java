package hust.soict.hedspi.aims.screen.manager;

import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.Playable;
import java.awt.event.*;
import javax.swing.*;
import java.awt.*;

public class MediaStore extends JPanel { // [cite: 464]
    private Media media; // [cite: 464]

    public MediaStore(Media media) { // [cite: 465]
        this.media = media; // [cite: 466]
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); // [cite: 467]

        JLabel title = new JLabel(media.getTitle()); // [cite: 468]
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15)); // [cite: 469]
        title.setAlignmentX(CENTER_ALIGNMENT); // [cite: 469]

        JLabel cost = new JLabel("" + media.getCost() + " $"); // [cite: 470]
        cost.setAlignmentX(CENTER_ALIGNMENT); // [cite: 470]

        JPanel container = new JPanel(); // [cite: 471]
        container.setLayout(new FlowLayout(FlowLayout.CENTER)); // [cite: 472]

        if (media instanceof Playable) { // [cite: 473, 486]
            JButton playButton = new JButton("Play"); // [cite: 475]
         // Thêm bộ lắng nghe sự kiện click cho nút Play
            playButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Tạo một hộp thoại JDialog mới
                    JDialog dialog = new JDialog();
                    dialog.setTitle("Playing Media");
                    dialog.setSize(300, 200);
                    dialog.setLayout(new BorderLayout());
                    
                    // Hiển thị tên media đang được phát
                    JLabel playLabel = new JLabel("Now playing: " + media.getTitle());
                    playLabel.setHorizontalAlignment(JLabel.CENTER);
                    dialog.add(playLabel, BorderLayout.CENTER);
                    
                    dialog.setLocationRelativeTo(null); // Hiển thị ở giữa màn hình
                    dialog.setVisible(true);
                }
            });
            container.add(playButton); // [cite: 476]
            
        }

        this.add(Box.createVerticalGlue()); // [cite: 477]
        this.add(title); // [cite: 478]
        this.add(cost); // [cite: 479]
        this.add(Box.createVerticalGlue()); // [cite: 480]
        this.add(container); // [cite: 481]

        this.setBorder(BorderFactory.createLineBorder(Color.BLACK)); // [cite: 482]
    }
}