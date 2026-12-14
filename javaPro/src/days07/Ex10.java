package days07;

public class Ex10 {

	public static void main(String[] args) {

		int n =getNumberGreaterThanOen();
		int result = sumToN(n);
		
		System.out.printf("1~5d=%d\n", n, result);
		

	}
	
	private static int getNumberGreaterThanOen() {
		// TODO Auto-generated method stub
		return 0;
	}

	public static int sumToN(int n) {
		int sum =0;
		for (int i = 1; i <=n; i++) {
			sum += i;// sum = su+ i;
		}
		return sum;
	}
	
	
}
