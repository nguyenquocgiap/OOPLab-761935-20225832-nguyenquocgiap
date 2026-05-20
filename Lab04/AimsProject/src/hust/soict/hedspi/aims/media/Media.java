package hust.soict.hedspi.aims.media;
import java.util.Comparator;
public abstract class Media implements Comparable<Media> {
    private int id;
    private String title;
    private String category;
    private float cost;
    public Media() {

    }

    public Media(String title, String category, float cost) {

        this.title = title;
        this.category = category;
        this.cost = cost;
    }
 // Bộ so sánh 1: Sắp xếp theo Tiêu đề (A-Z) trước, nếu trùng thì sắp xếp theo Giá (Giảm dần)
    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new Comparator<Media>() {
        @Override
        public int compare(Media m1, Media m2) {
            int titleDiff = m1.getTitle().compareToIgnoreCase(m2.getTitle());
            if (titleDiff != 0) {
                return titleDiff; // Khác nhau thì xếp theo chữ cái
            }
            // Nếu trùng tên, xếp theo giá giảm dần
            return Float.compare(m2.getCost(), m1.getCost()); 
        }
    };

    // Bộ so sánh 2: Sắp xếp theo Giá (Giảm dần) trước, nếu trùng giá thì xếp theo Tiêu đề (A-Z)
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new Comparator<Media>() {
        @Override
        public int compare(Media m1, Media m2) {
            int costDiff = Float.compare(m2.getCost(), m1.getCost());
            if (costDiff != 0) {
                return costDiff; // Khác nhau thì xếp theo giá
            }
            // Nếu trùng giá, xếp theo chữ cái
            return m1.getTitle().compareToIgnoreCase(m2.getTitle());
        }
    };
    // Các hàm Getter và Setter chung cho mọi Media
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public float getCost() {
        return cost;
    }

    public void setCost(float cost) {
        this.cost = cost;
    }
 // Ghi đè phương thức equals() để so sánh 2 Media
    @Override
    public boolean equals(Object obj) {
        // Kiểm tra xem có trỏ đến cùng một vùng nhớ không
        if (this == obj) {
            return true;
        }
        // Kiểm tra null và kiểu dữ liệu (tránh lỗi ClassCastException)
        if (obj == null || !(obj instanceof Media)) {
            return false;
        }
        // Ép kiểu (cast) obj về Media
        Media other = (Media) obj;
        // 2 Media giống nhau nếu có cùng title
        return this.getTitle() != null && this.getTitle().equalsIgnoreCase(other.getTitle());
    }
 // Phương thức sắp xếp mặc định (khi dùng Collections.sort() mà không truyền Comparator)
    @Override
    public int compareTo(Media other) {
        // Mặc định sắp xếp theo Tiêu đề trước
        int titleDiff = this.getTitle().compareToIgnoreCase(other.getTitle());
        if (titleDiff != 0) {
            return titleDiff;
        }
        // Nếu tiêu đề trùng nhau, ưu tiên giá cao hơn
        return Float.compare(other.getCost(), this.getCost());
    }
}