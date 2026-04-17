package hust.soict.hedspi.aims.media;

public class Disc extends Media {
    private int length;
    private String director;

    public int getLength() {
        return length;
    }

    public String getDirector() {
        return director;
    }

    // Constructor mặc định
    public Disc() {
        super();
    }

    // Constructor có truyền tham số
    public Disc(String title) {
        super();
        this.setTitle(title);
    }

    // Constructor đầy đủ
    public Disc(String title, String category, String director, int length, float cost) {
        super();
        this.setTitle(title);
        this.setCategory(category);
        this.setCost(cost);
        this.director = director;
        this.length = length;
    }
}