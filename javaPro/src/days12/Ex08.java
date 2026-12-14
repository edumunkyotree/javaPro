package days12;
//this 키워드
//     1. 정의 : 현재 객체에 자기 자신을 가리키는 참조변수
//     예)
//      m : 변수, 참조변수, 지역변수, 배열명
//      int [] m = new int[3];
//      p1 : 년수, 참조변수, 지역변수, 객체
//      Point p1 = new Point(1,2);
//		2. 용도 3가지
//		1)멤버를 가리킬 대의 this
//      2) 다른 생성자를 호출할 때의 this
// 		3) 단독(홀로)사용될 때의 this
//			-첫번째 경우: 매개변수로 this가 사용되는 경우
//			-두번째 경우: 리턴값으로 this가 사용되는 경우
public class Ex08 {

	public static void main(String[] args) {
		
//		Point p1 = new Point();
		
//		p1.dispPoint(); // > x = 10, y = 20
		
	Point p2 = new Point(5,7);
		
//		2p.dispPoint(); // > x = 5, y = 7
		
		
//		Point xx = new Point (p2);
//		xx.dispPoimt();
//		p1.dispPoint();
		
		//메서드 체이닝
//		p1
//		.plus(p2)
//		.dispPoint();
		
		//p2.pius(p1);
		
				
		
		
		
	}

}
