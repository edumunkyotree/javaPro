package days07;

import java.util.Iterator;

public class Ex05 {

	private static char[] style;


	@SuppressWarnings("unused")
	public static void main(String[] args) {
		// 메서드(method)설명
		
		Ex05.drawLine(10); //멤서드 호출부분
		System.out.println("부서명 : 사원명");
		Ex05.drawLine(50); String string = "------------";//선 긋는 특정작업 100줄가정
		System.out.println("영업부 : 누렁이");
		System.out.println("총무부 : 개순이");
		System.out.println("생산부 : 망투");
		Ex05.drawLine(10); String string2 = "------------";//선 긋는 특정작업 100줄가정
		drawLine(); //멤서드 호출부분
		
	}
	//메서드 이름은 동일하고 매개변수 갯수나 타입이 다른 중복함수를 선언할 수 있다.
	//중복함수 == Ovderloading(오버로딩)
	// 매서드 선언
//	Duplicate method drawLine() in type Ex05
	public static void drawLine(int n) {
		System.out.println("=");//선 긋는 특정작업 100줄가정
		for (int i = 1; i <= n; i++) {
			System.out.print(style);
			
		}
	}
	

//매서드 선언
	public static void drawLine() {
		System.out.println("=----------=");//선 긋는 특정작업 100줄가정
	}
}