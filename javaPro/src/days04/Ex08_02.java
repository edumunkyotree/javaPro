package days04;//[ 문제 3] 1~10 까지의 합 구해서 출력(for)문 사용해서 1+2+3+4+5+6+7+8+9+10=55

public class Ex08_02 {

	public static void main(String[] args) {

		//String nema = ("임문교");


			
		int sum = 0;		
		for (int i = 1; i <= 10; i++) {
			System.out.printf("%d+", i);
			sum += i;

		}
		System.out.printf("=%d\n", sum);

	}

}
