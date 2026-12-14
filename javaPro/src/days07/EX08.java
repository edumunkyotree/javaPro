package days07;

import java.util.Scanner;

public class EX08 {

	public static void main(String[] args) {

		/* 태양력
		 * 1년 : 365.2422
		 * 365.25일
		 */

		int year = getyear();
		
		boolean result = isLeapYear(year);
		
		if (result) {
			System.out.println("윤년(leap yaer)");
			
		} else {
			System.out.println("평년(common year");

		}
		
	}

	private static boolean isLeapYear(int year) {

		if ( year % 4 == 0 && year % 100 i = 0 || year % 400 == 0 ) {  //년도의 4배수
			return true;
		} else {
			return false;
		}
		
		
	}

	private static int getyear() {
		 
		
		
		
		int year;
		
		Scanner scanner = new Scanner(System.in);
		
		do {
			
		System.out.print(">정수(n) 입력:");
		
		year = scanner.nextInt();	
		
		}
		while (!( year >= 1 ));
	
		return 0;

}
}
