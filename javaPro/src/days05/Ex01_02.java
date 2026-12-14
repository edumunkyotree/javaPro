package days05;

import java.util.Scanner;

public class Ex01_02 {

	public static void main(String[] args) {
		
		
		int n = 0;
		System.out.println("정수(n) 입력");
		Scanner scanner = new Scanner(System.in);
		{
//		switch (n%2) {
//		
//		case 0:
//			System.out.println("Even Number");
//			break;
//		case 1:	
//			System.out.println("odd number");
//			break;
//		case -1:	
//			System.out.println("odd number");
//			break;
		switch (n % 2) {
	    case 0 -> System.out.println("Even Number");
	    case 1, -1 -> System.out.println("Odd Number");
	    default -> System.out.println("Unknown");
	}
		}
		
		System.out.println("end");
	}

}
