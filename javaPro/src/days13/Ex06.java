package days13;
// [클레스들 간의 관계]
// 1. 집합(소속) 관계: 완성품- 부품 객체관계
//                  자동차    엔진부품
//                  has - a 관계
//
// 2.상속 관계: is - 관계
public class Ex06 {

	public static void main(String[] args) {
		Engine engine = new Engine();

		Car myCar = new Car(); // 생성자를 사용한 의존성 주이비(DI)
		myCar.setEngine(engine);
		myCar.speedUp(100);
		
		Engine newEngine = new Engine();
		myCar.setEngine(newEngine); //setterf를 사용한 의존성 주입(DI)
		
		int speed = myCar.getEngine().speed;
		System.out.println("myCar speed:" + speed);
		
		System.out.println("end. ");

	}

}
