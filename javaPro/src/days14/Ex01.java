package days14;
/* 상속의 정의 부모 클래스의 필드와 메소들르 자식 클래스에 게 물려줄 수 있음
 * 다중 상속 허용하지 않음.extends뒤로 하나의 부모 클래스만 상속
 * 부모 메소드의 선언부(리턴타입, 메소드 이름, 매개변수) 와 동일해야 함
 * 접근 제한을 더 강하게 오버라이딩 할 수 없음(public > private으로 변경 불가
 * 새로운 예외를 throws 할 숭 벗음
 */
public class Ex01 {

	public static void main(String[] args) {
		
//		Shape s = new Shape();
					//생성자
//		Triangle t = new Triangle();
//		t.getArea();
	

	Circle c = new	Circle(10);
	double area = c. getArea();
	System.out.println( area);
	

	}

}

//도형 클래스 
//삼각형 클래스
//원 클래스


class Shape {
   // 디폴트 생성자
   public Shape() {
      System.out.println("> Shape 디폴트 생성자 호출됨.");
   }

   // 면적을 구해서 반환하는 메서드 
   public double getArea() {
      System.out.println("도형의 면적을 계산해서 반환하는 메서드.");
      return 0.0;
   }
}
// 원 클래스
class Circle extends Shape{
	
	//  반지름 필드
	int radius;
	static double PI = 3.141592;
	
	//디폴트 생성자
	public Circle() {
		super();
		
	}

	public Circle(int radius) {
		super();
		this.radius = radius;
	}

	@Override
	public double getArea() {
		return PI * radius *radius;
	}
	
	
	
}


// 삼각형 클래스 
class Triangle extends Shape{
   
   int width;  // 가로
   int height; // 높이

   // 디폴트 생성자 
   public Triangle() {
      super();
      System.out.println("> Triangle 디폴트 생성자 호출됨.");
   } 

   // 면적을 구해서 반환하는 메서드 
   public double getArea() {
      System.out.println("Triangle의 면적을 계산해서 반환하는 메서드.");
      return (double)1/2*width*height;
      
      
   }
}


