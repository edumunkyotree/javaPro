package days10;


// 신형 자동차 클레스 선언
public class Car {

	//클레스의 구성요소 "맴버" = 변수 + 함수
	public String name = null; // 차 이름
	public int speed = 0;   // 차 속도
	public int  wheelCount =4; // 바퀴 수
	
	
	//맴버함수(매서드)
	// 출발 메서드
    void go() {
        System.out.println("자동차가 출발합니다.");
    }

    // 정지 메서드
    void stop() {
        System.out.println("자동차가 정지합니다.");
        
        
        
    }
    
    // 자동차의 정보를 출력하는 메서드
    public void dispCarInfo() {
    	System.out.printf("😒 차이름:%s, 차속도: %d\n", name, speed);
    }
    
}
