package hust.soict.hedspi.aims.media;

import java.util.ArrayList;
import java.util.List;

public class CompactDisc extends Disc implements Playable {
    // 1. Thêm 2 thuộc tính riêng của CD
    private String artist;
    private List<Track> tracks = new ArrayList<Track>(); // Danh sách các bài hát

    // 2. Getter cho artist
    public String getArtist() {
        return artist;
    }

    // 3. Constructor
    public CompactDisc(String title, String category, String director, float cost, String artist) {
        super(title, category, director, 0, cost); // Truyền 0 cho length vì length của CD tính bằng tổng track
        this.artist = artist;
    }

    // 4. Phương thức thêm Track (kiểm tra trùng lặp)
    public void addTrack(Track track) {
        if (tracks.contains(track)) {
            System.out.println("The track '" + track.getTitle() + "' is already in the CD.");
        } else {
            tracks.add(track);
            System.out.println("The track '" + track.getTitle() + "' has been added to the CD.");
        }
    }

    // 5. Phương thức xóa Track
    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("The track '" + track.getTitle() + "' has been removed from the CD.");
        } else {
            System.out.println("The track '" + track.getTitle() + "' is not in the CD.");
        }
    }

    // 6. Tính tổng độ dài của CD (Ghi đè hàm getLength từ Disc)
    @Override
    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength(); // Cộng dồn độ dài từng bài hát
        }
        return totalLength;
    }
 // Triển khai phương thức play()
    @Override
    public void play() {
        System.out.println("Playing CD: " + this.getTitle());
        System.out.println("CD total length: " + this.getLength());
        
        // Vòng lặp để phát từng bài hát trong đĩa CD
        for (Track track : tracks) {
            track.play();
        }
    }
 // Phương thức toString để in thông tin CD
    @Override
    public String toString() {
        return "CD - [" + this.getTitle() + "] - [" + this.getCategory() + "] - [" 
               + this.getDirector() + "] - [" + this.getLength() + "]: [" + this.getCost() + "] $";
    }
}