package hust.soict.hedspi.aims.media;

public class Track implements Playable {    private String title;
    private int length;

    public String getTitle() {
        return title;
    }

    public int getLength() {
        return length;
    }

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }
 // Triển khai phương thức play()
    @Override
    public void play() {
        System.out.println("Playing track: " + this.getTitle());
        System.out.println("Track length: " + this.getLength());
    }
 // Ghi đè phương thức equals() để so sánh 2 Track
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Track)) {
            return false;
        }
        // Ép kiểu (cast) obj về Track
        Track other = (Track) obj;
        // 2 Track giống nhau nếu cùng tên và cùng độ dài
        return this.getTitle() != null && this.getTitle().equalsIgnoreCase(other.getTitle()) 
               && this.getLength() == other.getLength();
    }
}