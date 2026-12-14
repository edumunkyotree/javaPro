package days15;

import days14.Employee;
import days14.Regular;
import days14.SalesMan;
import days14.Temp;

public class EX01 {
	
	public static void main(String[] args){

		//추상(abatract) 메서드
		//추사(abstract) 클레스
		//추상화
		
		//추상클래스는 불완전한 클래스 이기에 객체를 new 연산자로 생성할 수 없다
		//Employee emp1 = Employee();
		/*[1]
		Regular emp1 = new Regular("임문교", "서울 영등포구", "010-8474-3894", "2023.12.22-3", 5000000);	
		
		SalesMan emp2 =  new SalesMan("오영범", "서울 성북구", "010-9867-3422", "2026-10-11", 1000000,20,  1500000);
	
		Temp emp3 = new Temp("이창익", "서울 강북", "010-4334-3894", "2022.02.12", 15, 200000);
		
		
		
		System.out.println(emp1.getPay());
		System.out.println(emp2.getPay());
		System.out.println(emp3.getPay());
		*/
		/*
		//[2]
		Employee emp1 = new Regular("임문교", "서울 영등포구", "010-8474-3894", "2023.12.22-3", 5000000);	
		
		Employee emp2 =  new SalesMan("오영범", "서울 성북구", "010-9867-3422", "2026-10-11", 1000000,20,  1500000);
	
		Employee emp3 = new Temp("이창익", "서울 강북", "010-4334-3894", "2022.02.12", 15, 200000);
		*/
		/*
		//[3] 클래스 배열
		Employee [] emps = new Employee[3];
		emps [0] = new Regular("임문교", "서울 영등포구", "010-8474-3894", "2023.12.22-3", 5000000);
		emps [1] = new SalesMan("오영범", "서울 성북구", "010-9867-3422", "2026-10-11", 1000000,20,  1500000);
		emps [2] = new Temp("이창익", "서울 강북", "010-4334-3894", "2022.02.12", 15, 200000);
		*/
		
		//[4] 클래스 배열 초기화
		
		Employee [] emps = {
				new Regular("임문교", "서울 영등포구", "010-8474-3894", "2023.12.22-3", 5000000),
				new SalesMan("오영범", "서울 성북구", "010-9867-3422", "2026-10-11", 1000000,20,  1500000),
				new Temp("이창익", "서울 강북", "010-4334-3894", "2022.02.12", 15, 200000)
		};
		
		for (int i = 0; i < emps.length; i++) {
			System.out.println(emps[i].getPay());
			
		}
		
		
	}//main
	
}// class