package days14;
/*
 * final 매서드 : 메소드를 선언할 때final키워들 붗이면 Override 할 수 없음 없음
 * final 클래스 부모 클래스가 될 수 없어 자식 크래스를 만들 수 없음
 */
public class Ex02 {

	public static void main(String[] args) {

		Parent p = new Parent();
		

	}// main

}//class

class Parent extends Object {
	
	// 걷다 메서드
	public void walking() {
		System.out.println(" > 천천히 걷기.");
	}
	
}

//final class Child extends Parent {
class Child extends Parent{	
	//Cannot override the final method from Parent
//	@Override
// protected void walking()	
	public void walking() {// 오버라이딩할 때 접근 제한자를 부모보다 좁게 만들 수 없기 때문
		System.out.println(" > 조금 빠르게 걷기.");
//	}
	}
}
//The type GrandChild cannot subclass the final class Child
class GrandChild extends Child{
	
}





