package days07;

import java.util.Arrays;
import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {

		int score;
		
		Scanner scanner = new Scanner(System.in);
		
		do {
			
		System.out.print(">점수를 입력하세요:");
		
		score = scanner.nextInt();	
		} while (!(score >= 0 && score <=100)); //유효성 검사
		
		
		
	//	System.out.println( score);
		
		if (score >=90 ) {
			System.out.println("수");
			
		}
		else if (score >=80 ) {
			System.out.println("우");
			
		}
		else if (score >=70 ) {
			System.out.println("미");
			
		}
		else if (score >=60 ) {
			System.out.println("양");
			
		}
		else {
			System.out.println("가");
			
		}
	}

}
