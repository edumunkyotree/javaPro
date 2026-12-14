package days05;

public class Ex02 {

	@SuppressWarnings("unused")
	public static void main(String[] args) {


	int sum = 0;
	for (int i = 1; i<= 10 ; i ++) {
		if( i%2 != 0)
		System.out.printf("%d+", i );
		sum += i;
	}
		System.out.printf("=%d\n , sum");
	}

}
