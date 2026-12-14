package days04;

public class Ex02_02 {

	public static void main(String[] args) {

		// 1~10까지의 홀수의 합
		// 1+3+5+7+9=25
		// int sum = 0;

		// for (int i = 1; i <= 10; i++) {

		// if (i % 2 != 0) {
		// System.out.print(i);

		// if (i < 9) {
		//
		// System.out.print("+");
		// }
//
		// sum += i;
		// }
		// }
//
//        System.out.println("=" + sum);

		int sum = 0;

		for (int i = 1; i <= 10; i += 2) {
			System.out.print(i);

			if (i < 9) {
				System.out.print("+");
			}

			sum += i;
		}

		System.out.println("=" + sum);
	}

}
