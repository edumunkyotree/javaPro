package days06;

public class Ex03_03 {

	public static void main(String[] args) {
		
		// 10명의 국어점수를 저장할 배열선언
		// 10명의 이름을 저장할 배열 선언
		
		int []  kors;
		kors = new int [10];
		
		//변수는 반드시 사용하기전에 반드시 초기화를 해야 된다.
		//배열은 초기화를 하지 않더라도 그 자료형의 초기값으로 초기화 되어져 있다.
		//즉, int 배열이기 때문에 int의 기본값인 0으로 초기화돼어져 있다.

		String [] names = new String[10];
		
		//System.out.println(names.length);
		
		for (int i = 0; i < kors.length-1; i++) {
			System.out.printf("kors%d=%d\n", i ,kors[i]);
		
	}
	}

}
