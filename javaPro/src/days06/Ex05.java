package days06;

public class Ex05 {

	public static void main(String[] args) {

		//0.0 <=(int)(Math.random()*45)+1 <= 45
		
		for (int i = 1; i <= 6; i++) {
			int lottoNumber = (int)(Math.random()*45)+1;
			System.out.println( lottoNumber );
		}
		
	}

}
