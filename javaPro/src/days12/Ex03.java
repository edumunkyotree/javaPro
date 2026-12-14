package days12;
//static 키워드 설명
//저축(Save) 클레스 선언
public class Ex03 {

	public static void main(String[] args) {
		
		//클레스 변수는 클래스명. 필드명
		//인스턴스 변수는 객체명. 필드명
		//The field Save.rate is not visible
		
		
		//System.out.println(Save.rate);
//		Save.setRate(0.009);
//		System.out.println(Save.getRate);

		Save p1 = new Save("누렁이", 150000000, 0.04);
		Save p2 = new Save("개순이",  50000000, 0.04);
		Save p3 = new Save("망투",   100000000, 0.04);
		Save p4 = new Save("백구",    80000000, 0.04);
		
//		Save.setRate(0.08);

		p1. setRate(0.7);
		
		p1.dispSave();
		p2.dispSave();
		p3.dispSave();
		p4.dispSave();
		
	}

}
