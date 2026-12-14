package days14;

/**
 * @author kenik
 * @date 2026. 12. 10. 오후 1:56:15
 * @subject 
 * @content
 *   1. 사원클래스(Employee): 사원이라면 공통적으로 가지고 있는 멤버들을 구현한 클래스
 *   2. 정규직클래스(Regular)
 *   3. 영업직클래스(SalesMan)
 *   4. 임시직클래스(Temp)
 *   [ 상속 계층도 ]
		
		         Object            모든 클래스의 최상위 부모 클래스이다. 
		           ↑                
                Employee           
          ↑                  ↑
        Regular             Temp
          ↑
       SalesMan
       
       1. 상속성 정리
       2. 다형성 / 인터페이스
       3. 클래스 간의 형변환( 업캐스팅/ 다운캐스팅 )
       4. 오버로딩/ 오버라이딩
       5. 추상화(추상메소드, 추상클래스)
       6. this, super 키워드 설명
       7. final 키워드 설명.
       등등
 */
public class Ex04 {

	public static void main(String[] args) {
		
		/*
		// 1. Employee 사원 객체 생성
		Employee emp1 = new Employee("조래현", "서울 강남구", "010-1234-1234", "2025-03-22");
		emp1.dispEmpInfo();
		*/
		
		/*
		// 2. Regular 사원 객체 생성
		Regular emp2 = new Regular("임문교", "서울 영등포구", "010-8472-2342", "2023-12-22-3", 5000000);
		emp2.dispEmpInfo();
		System.out.println( "정규식 사원 급여: " + emp2.getPay() );
		*/
		
		/*
		//  부모타입   객체 =  자식 객체 생성
		// 1. 자동으로 형 변환
		// 2. 클래스의 형 변환 중에 업캐스팅( upcasting )
		Employee emp2 = new Regular("임문교", "서울 영등포구", "010-8472-2342", "2023-12-22-3", 5000000);
		O emp2.dispEmpInfo();
		X System.out.println( "정규직 사원 급여: " + emp2.getPay() );
		*/
		
		/*
		Regular emp3 =  new SalesMan("오영범", "서울 성북구", "010-9867-3422", "2026-10-11", 1000000, 20, 1500000);
		emp3.dispEmpInfo();
		System.out.println( "영업직 사원 급여: " + emp3.getPay() );
		*/
		
		
		Employee emp4 = new Temp("이창익", "서울 강북", "010-4334-3894", "2022.02.12", 15, 200000);		
		//emp4.dispEmpInfo();
		//System.out.println( "임시직 사원 급여: " + emp4.getPay() );
		
		// 다운캐스팅(downcasting) : 자동 형변환이 되지 않는다. 강제로 형변환을 해야 된다.
		// 클래스 간에 강제로 형변환을 할 때  () cast연산자
		@SuppressWarnings("unused")
		Temp emp = (Temp) emp4;
		

	} // main

} // class









