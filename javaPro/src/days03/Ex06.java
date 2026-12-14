package days03;

public class Ex06 {

	public static void main(String[] args) {
		
		
		int x =10;
		int y =20;
		
		System.out.printf("> x=%d, y=%d\n",x,y);
		
		// 두 기억공간의 값 바꾸는 코딩
		int temp = y;
		y = x;
		x =temp;
		
		
		
		System.out.printf("> x=%d, y=%d\n",x,y);
		

	}

}
