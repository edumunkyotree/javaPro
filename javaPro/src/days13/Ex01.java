package days13;
// 매개 변수로 사용되는 this
// this의 3번째 용도중 - 매개 변수로 사용되는 this 맴버, 생자에서 또다른 생성자, 단독으로 사용될때
public class Ex01 {

	public static void main(String[] args) {

		Calc myCalc = new Calc();
		myCalc.btnExec.btnExec_click();
		

	}

}
// 계산기 클래스 선어
class Calc{
	// 필드
	//24 각종 버튼
	// 출력할 부분( console )
	Button btnExec = null;
	Button btnPlus = null;
	
	// 디폴트 생성자 호출
	Calc(){
		init();
		
	}

	private void init() {
		this.btnExec = new Button("[ = ]",this);// this현재 객체 주소값을 갖는 참조 변수

		
		
	}
	//계산 화면을 출력하는 메서드
	public void execDispResult(String result) {
		System.out.printf("[화면 결과 출력]%s\n", result);
	}
	
}

// 버튼 클래스 선언
class Button{
	//필드
	String text;
	Calc calc;
	
	// 디폴트 생성자
	Button(){} 
	Button(String text, Calc calc){
		this.text = text;// this 멤버를 가리킬 때의 this(1용도)
		this.calc = calc;
		
	}
	
	public void btnExec_click() {
		String result =  ("3 + 5 = 8");
		this.calc.execDispResult(result);
//		계산기객체.execDispResult(result);
	}
	
}