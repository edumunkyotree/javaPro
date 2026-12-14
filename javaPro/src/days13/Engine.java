package days13;
// 엔진 클래스 선언
public class Engine {
	
	// 필드
//	private String model;//엔진 모델명
//	private int displacement;// 배기량
//	private int horsepower;//마력
//	private boolean running;// 시동 상태
	public int speed;
	
	void moreFuel(int fuel) {
		this.speed += fuel * 0.05;
	}
	void lessFuel(int fuel) {
		this.speed -= fuel * 0.05;
	}
	void stop() {
		this.speed =0;
	}
	//생성자
	//메서드

}
