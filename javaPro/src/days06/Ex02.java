package days06;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {

		int kor;
		Scanner scanner =new Scanner(System.in);
		
		// 0 <= kor && kor <= 100
		// !(0 <= kor && kor <= 100)
		// 0 > kor || kor > 100
		
		boolean flag = false;
		
		do {
		
			if( flag == true) {
				System.out.println(" > 입력을 잘못했어요!!!\n > 0~100 정수만 입력해 주세요");
			}
			
		flag = true;
		System.out.print("> 국어점수를 입력(0~100):");
		kor = scanner.nextInt();
		} while  ( 0 > kor || kor > 100);
			//(0 <= kor && kor <= 100); x
			//( !(0 <= kor && kor <= 100));
			//( 0 > kor || kor > 100);
		
		System.out.printf(">입력받은 국어 점수 : %d\n", kor);
		
		/*
		int n = 3;
		while (조건식) {//참
			
			
		}
		do {
			
		}while (n > 5);
		
		
		}*/

	}

}
