package days03;

public class Ex12_04 {

	public static void main(String[] args) {
       
		boolean flag = false;
		System.out.println(flag);//false

	
	
		System.out.println(flag); //Rue
		
		System.out.println(flag);//false
		
		
		//  *    +
		// &&   ||
		
		// && 일반 논리 AND 연산자
		// true && true -> true
		// true && false -> false
		// false && true -> false
		// false && false -> false
		//3> 5 && 10< 100
		System.out.println( 3 > 5 && 10 < 100);
		
		// || 일반 논리 or 연산자
		// true && true -> true
		// true && false -> false
		// false && true -> false
		// false && false -> false
		System.out.println( 10 < 100 || 3 > 5);
		
		/* [1]
		// ! 부정(NOT) 연산자
        // !true -> false
		// !false -> true
		System.out.println(!( 3 > 5));
		System.out.println(!true);
		*/
		
		
	}

}
