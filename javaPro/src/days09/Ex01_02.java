package days09;

public class Ex01_02 {


	public static void main(String[] args) {
/*
		int result = sum(10);
		System.out.println( result);
		System.out.println(sum(5));
	*/
	}

	public static int sum (int n) {


		int result =  0; 
		for (int i = 1; i <= n; i++) {
			result += i;

		}
		return result;
	}
	// recursiveSum(5)
	//return 5 + 4 + 3 + 2 + 1;
	public static int recarsiveSum (int n) {


		if( n== 1) return 1; 
		else       return n + recarsiveSum(n-1);

		}
		

}

