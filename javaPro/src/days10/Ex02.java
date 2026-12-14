package days10;
//닭갈비, 불고기, 보쌈, 코다리
public class Ex02 {

	public static void main(String[] args) {
		// 변수, 지역변수, 참보변수, 배열
		
		int [] m = new int[3];
		m[0] =100;
		System.out.println(m[0]);
		
	
		//변수, 지역변수, 참조변수, 객체
		Car myCar = new Car() ;
		//  객체명, 필드명
		myCar.name ="k9";
		System.out.println( myCar.name );
		
		//객체명. 메서드명
		myCar.dispCarInfo();
	}

}
