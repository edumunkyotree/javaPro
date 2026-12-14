package days08;

public class Ex0402 {

	public static void main(String[] args) {

	//1-2+3-4+5-6+7-8+9-10+=5
		boolean sw = true;
		int sum = 0;
		for (int i = 1; i <= 10; i++) {
			if (sw) {  //홀수
			System.out.printf("%d-",i);
			sum += i;
			//sw = false;
			} else {   //짝수
				System.out.printf("%d+", i);
				sum -= i;
				//sw = true;
				
			}
			
			sw = ! sw;
		}
		System.out.printf("=%d\n", sum);

	}

}
