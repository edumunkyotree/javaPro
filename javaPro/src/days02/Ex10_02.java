package days02;

public class Ex10_02 {
	
	private static final String name = null;

	public static void main(String[] args) {
		
		
		// Type mismatch: cannot convert from String to byte
	      // byte kor = "이창익";
	      
	      // Type mismatch: cannot convert from boolean to byte
	      // byte kor = true;
	      
	      // [형(Type)변환]
	      // 1. 자동 형변환 : 2가지
	      //   1) 첫 번째 경우
	      int i = 100;
	      byte j = 5;
	      
	      i = j;  // 작은 우측자료형은 큰 좌측자료형에 자동으로 형변환 된다. ( 대입 )
	      System.out.println( i );
	      
	      //   2) 두 번째 경우
	      System.out.println( i + j );  // 작은 자료형 연산 큰 자료형 -> 큰자료형
	      
	      // 2. 강제 형변환
	      short tot = 298;
	      // double avg = to / 3.0;   // short / int == 99
	      double avg = (double)tot / 3;   // short / int == 99
	      // 99.333333333333333333333333333333
	      System.out.println( avg ); // 99.0
	      
	      
	      // ( 3 + 5 ) * 2 = ??   () 최우선 연산자
	      // 강제형변환 연산자   (강제로 변환하고자하는 자료형)
	      // CAST 연산자
	      
	      Object kor;
		  Object mat;
		  Object eng;
		  System.out.println();
	}

}
