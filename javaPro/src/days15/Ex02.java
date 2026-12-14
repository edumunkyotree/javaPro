package days15;

import days14.Employee;
import days14.Regular;
import days14.SalesMan;
import days14.Temp;

//매개변수 다형성
public class Ex02 {

	public static void main(String[] args) {
		Regular emp1 = new Regular("임문교", "서울 영등포구", "010-8474-3894", "2023.12.22-3", 5000000);
		
		사원급여출력(emp1);
		
		SalesMan emp2 =  new SalesMan("오영범", "서울 성북구", "010-9867-3422", "2026-10-11", 1000000,20,  1500000);
		
		//사원급여출력(emp2);
		
		Temp emp3 = new Temp("이창익", "서울 강북", "010-4334-3894", "2022.02.12", 15, 200000);
		
//		사원급여출력(emp3);
	}
	
	public static void 사원급여출력 (Employee emp ) { //매개변수 다형성
		
		if (emp instanceof SalesMan) {
			System.out.println("영업직 사원");
			
		} else if (emp instanceof Regular) {
			System.out.println("정규직 사원");
			
		} else if (emp instanceof Temp) {
			System.out.println("임시직 사원");
			
		}
		
		System.out.println(emp.getPay());
	}
	
	
	
	/*
	 * public static void 사원급여출력( Employee emp ) {  // 매개변수 다형성
      
       if( emp instanceof SalesMan ) {
          System.out.println("영업직 사원");
          SalesMan s =  (SalesMan) emp;
          s.getPay();
       }else if( emp instanceof Regular ) {
          System.out.println("정규직 사원");
          Regular g = (Regular) emp;
          g.getPay();
       }else if(emp instanceof Temp ) {
          System.out.println("임시직 사원");
          Temp t = (Temp) emp;
          t.getPay();
       }
      
      System.out.println( emp.getPay() );
   }
	 */
	
	
	
	/*
	public static void 사원급여출력 (Regular emp ) {
		System.out.println(emp.getPay());
	}
	public static void 사원급여출력 (SalesMan emp ) {
		System.out.println(emp.getPay());
	}
	public static void 사원급여출력 (Temp emp ) {
		System.out.println(emp.getPay());
	}*/
}
