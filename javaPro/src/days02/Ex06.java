package days02;

public class Ex06 {
	
	public static void main(String[] args) {
		
		// 각 이름, 등급, 나이, 키 변수를 선언하고 
	      // 임의의 값으로 초기화하여 아래 출력형식으로 출력하는 코딩을 하세요.
	      // [출력형식]
	      // 이름: "임문교", 등급: 'B', 나이: 20살, 키: 184.32cm
		
		
		String name = "임문교"; //%s
		char grade = 'B';     //%c
		int age = 20;         //%d
		double height = 184.32; //%f
				
		System.out.print("이름: \"" + name + "\", ");
		System.out.print("등급:" + grade + ", ");
		System.out.print("나이:" + age + "살, ");
		System.out.println("키:" + height + "cm");
		
        

}
}