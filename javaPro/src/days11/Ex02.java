package days11;

import days10.Car;

public class Ex02 {

	public static void main(String[] args) {

		// [클레스의 복사(capy)와 복제(cione)]
		Car c1 = new Car();
		c1.name = "k9";
		
//		Car c2 = new Car();
//		c2.name = "k5";
	
		// c1의 저장공간이 있는 인스턴스의 주소값을 c2의 저장공간에 할당
		// 클래스 복사(copy)
		Car c2 = c1;
		
		c1. name = "k5";
		System.out.println( c2.name);
		
		
		
		
		

	}

}
