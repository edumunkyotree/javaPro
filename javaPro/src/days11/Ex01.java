package days11;

import java.awt.DisplayMode;

import days10.Car;

public class Ex01 {

	public static void main(String[] args) {
// 변수 선언 형식
// 자료형 변수명;		
		Car myCar = new Car();
		//객체명.필드
		//객체명.메서드()
		myCar.name = "k9";
		
		System.out.println( myCar.name);
		
		// 차량정보를 출력하는 메서드를 호출하는 코딩일 하세요
		//객체명.매서드()
		myCar.dispCarInfo();
		
		


	}

}

/*
 *1. 객체, 클레스, 인스턴스 개념
 * 하나의 물건 또는 사람  작업현장또는 부속품의 종류를 이용한 공정  객체이전으 객체(제품--> 상품)
 * 2. oop : 객체를 지향하는 프로그래밍
 *    oop특징 : 캡슐, 상속, 다형성 
 * 3. 클레스의 구성요소 : 필드와 메서드 생성자 구성요소
 *    클레스의 선언형식  
 * 4. myCar 객체선언    
 */

