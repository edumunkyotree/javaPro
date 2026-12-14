package days05;

public class Ex04 {

	public static void main(String[] args) {

		//0.0 <= 실수double Math.random(); <1.0
//		for (int i = 1; i <= 10; i++) {
//			System.out.println(Math.rnadom());
//		}
		
		//0.0*45 <= double Math.random()*45 < 1.0*45
		//0 <=(int)(Math.random()*45) < 45
		//0+1 <= (int)(Math.random()*45)+1 <45+1
		//1 <= (Math.random()*45)+1 <46
		
		for (int i = 1; i <= 6; i++) {
			int lottoNumber = (int)(Math.random()*45)+1;
			System.out.println(lottoNumber);
			
		}
		
		
		
		
		

	}

}




// 45 중복체크 x
// 45 중복체크 0, 45 중복체크 0, 23 중복체크x
// 45 중복체크 0, 23 중복체크 0,  2 중복체크x
