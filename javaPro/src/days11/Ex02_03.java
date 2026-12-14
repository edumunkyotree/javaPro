package days11;

public class Ex02_03 {

	public static void main(String[] args) {

		point p = new point();
		p.x =10;
		p.y =20;
		
		System.out.printf("[1] x=%d, y=%d\n", p.x,p.y);
		
		swapXY(p);// Call By reference
		
		System.out.printf("[2] x=%d, y=%d\n", p.x,p.y);
				
		
		
	}

	private static void swapXY(point p) {// 클레스 복사
		int temp =p.x;
		p.x =p.y;
		p.y = temp;
		
		
	}

	
	
}
  class point{
	  int x;
	  int y;
  }