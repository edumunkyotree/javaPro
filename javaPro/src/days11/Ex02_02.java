package days11;

import days10.Car;

public class Ex02_02 {

	public static void main(String[] args) {

		Car c1 = new Car();
		c1.name = "k5";
		System.out.println( c1.name );
		// 객체명. 메서드명()
		Ex02_02 obj = new Ex02_02();
		obj.classCapy(c1);
		
		System.out.println( c1.name );
	}
	
	// Car c1 = c1 클레스 복사
	public void classCapy( Car c1) {
		c1.name = "kkk";
		System.out.println(">클레스 복사 메서드 호출됨.");
	}
}
