package days10;

public class Ex05 {

	public static void main(String[] args) {

		int x = 10;
		int y = 20;
		
		System.out.printf("[1] x=%d, y=%d\n", x, y);
		
		Ex05 ex =new Ex05();
		ex.swapXY(x,y);
		
		System.out.printf("[2] x=%d, y=%d\n", x, y);

	}
	
	public void swapXY(int x, int y) {
		int temp = x;
		x = y;
		y = temp;
		
		
	}

}
