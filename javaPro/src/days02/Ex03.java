package days02;

public class Ex03 {
	
	public static void main(String[] args) {
       //1. 본인의 이름을 저장할 name 변수를 선언하고 출력하는 코딩
       // 데이타타입(자료형) 변수명;
	    String name;
		name = "김혜린"; 
		name = "조래현";
		name = "임문교";//변수 초기화
		System.out.println(name);
		
//		String firstName;
//		String lastName;
//		String fullName;
		
		
		// , 콤마연산자; 나열
		String name1 = "임문교";
		String firstName, lastName, fullName;
		firstName ="문교";
		lastName ="임";
		System.out.println(lastName + " " + firstName);
		
		fullName = lastName + "-" + firstName;
		System.out.println(fullName);
    }
}