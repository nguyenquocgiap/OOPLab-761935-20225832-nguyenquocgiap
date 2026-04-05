
public class Aims {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Tạo một giỏ hàng mới
	    Cart anOrder = new Cart();
	    
	    // Tạo các đối tượng DVD mới và thêm chúng vào giỏ hàng
	    DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", 
	            "Animation", "Roger Allers", 87, 19.95f);
	    anOrder.addDigitalVideoDisc(dvd1);
	    
	    DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", 
	            "Science Fiction", "George Lucas", 87, 24.95f);
	    anOrder.addDigitalVideoDisc(dvd2);
	    
	    DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladin", 
	            "Animation", 18.99f);
	    anOrder.addDigitalVideoDisc(dvd3);
	    
	    // In ra tổng chi phí của các mặt hàng trong giỏ
	    System.out.println("Total Cost is: ");
	    System.out.println(anOrder.totalCost());
	 // --- NÂNG CẤP: In ra chi tiết giỏ hàng ---
        System.out.println("\n--- Chi tiet gio hang ban dau ---");
        anOrder.print();
        
        // --- PHẦN 13: Xóa thử một đĩa khỏi giỏ ---
        System.out.println("\n--- Thuc hien xoa dia Star Wars ---");
        anOrder.removeDigitalVideoDisc(dvd2); 
        
        // --- In lại giỏ hàng và tổng tiền để kiểm tra ---
        System.out.println("\n--- Chi tiet gio hang sau khi xoa ---");
        anOrder.print();
        System.out.println("Total Cost is: " + anOrder.totalCost());
	}
	}

