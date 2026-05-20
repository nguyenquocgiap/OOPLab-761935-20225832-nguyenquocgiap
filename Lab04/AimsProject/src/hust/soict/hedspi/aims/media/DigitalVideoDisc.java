package hust.soict.hedspi.aims.media;

// Cho DVD kế thừa từ Disc
public class DigitalVideoDisc extends Disc implements Playable {
    
    private static int nbDigitalVideoDiscs = 0;

    // Các Constructor giờ đây gọi super() để nhờ lớp Disc khởi tạo giúp
    public DigitalVideoDisc(String title) {
        super(title);
        nbDigitalVideoDiscs++;
        this.setId(nbDigitalVideoDiscs);
    }

    public DigitalVideoDisc(String title, String category, float cost) {
        super(title, category, null, 0, cost);
        nbDigitalVideoDiscs++;
        this.setId(nbDigitalVideoDiscs);
    }

    public DigitalVideoDisc(String title, String category, String director, float cost) {
        super(title, category, director, 0, cost);
        nbDigitalVideoDiscs++;
        this.setId(nbDigitalVideoDiscs);
    }

    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super(title, category, director, length, cost);
        nbDigitalVideoDiscs++;
        this.setId(nbDigitalVideoDiscs);
    }

    @Override
    public String toString() {
        return "DVD - [" + this.getTitle() + "] - [" + this.getCategory() + "] - [" 
               + this.getDirector() + "] - [" + this.getLength() + "]: [" + this.getCost() + "] $";
    }

    public boolean isMatch(String title) {
        return this.getTitle().toLowerCase().contains(title.toLowerCase());
    }
 // Triển khai phương thức play()
    @Override
    public void play() {
        System.out.println("Playing DVD: " + this.getTitle());
        System.out.println("DVD length: " + this.getLength());
    }
}