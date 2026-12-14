package days02;

public class EX10 {
	
	public static void main(String[] args) {
		//1. 학생의 이름을 저장할 변수 선언
		
		String name ="임문교";
        //2. 국어 점수를 저장할 변수 선언
	//    byte kor = 98;
		//byte eng = 37;
		//byte mat = 53;
		  byte kor = 98, eng = 37, mat = 53;
		  
          //3. 과목의 총점을 저장할 tot 변수 선언
		  //0~300 정수를 저장할 변수
		  
		  short tot = (short)( kor + eng + mat);
		  
	//String.out.println ="kor", "eng", "mat";
	
	
		// 1. 학생의 이름을 저장할 변수 선언
	      String name1 = "이창익";
	      // 2. 국어, 영어, 수학 점수를 저장할 변수 선언
//	      byte kor = 98;
//	      byte eng = 37;
//	      byte mat = 53;      
	      
	      // 3. 3과목의 총점을 저장할 tot 변수 선언
	      // 0~300 정수를 저장할 변수
	      // Type mismatch: cannot convert from int to short
	      //           b + b + b
	      // byte 0 :  0000 0000
	      // int  0 :  0000 0000 0000 0000 0000 0000 0000 0000
	      // long 0 :  0000 0000 0000 0000 0000 0000 0000 0000 0000 0000 0000 0000 0000 0000 0000 0000
	      // 0L
	      short tot1 = (short)(kor + eng + mat);
	      double avg = (double)tot1 / 3;
	
	
}
	}
