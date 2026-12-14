package days09;

public class Ex01 {
//재귀 함수 : 함수 안에서 자기 자신을 다시 호출 하는 함수
	public static void main(String[] args) {

		//함수 호출 부분
		disp();

	}
	// 함수 선언 부분
		public static void disp() {
			System.out.println("특정 기능 수행하는 함수.");
			System.out.println("특정 기능 수행하는 함수.");
			
			disp();
		}
}
