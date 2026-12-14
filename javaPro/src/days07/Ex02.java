package days07;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {

int score;
		
		Scanner scanner = new Scanner(System.in);
		
		do {
			
		System.out.print(">점수를 입력하세요:");
		
		score = scanner.nextInt();	               //89
		} while (!(score >= 0 && score <=100)); //유효성 검사
		
		//switch문 사용해서 수~가 출력
		
		/*switch (score / 10) {
			case 10:
			
			
			case 9:
                System.out.println("수");
                break;

            case 8:
                System.out.println("우");
                break;

            case 7:
                System.out.println("미");
                break;

            case 6:
                System.out.println("양");
                break;

            default:
                System.out.println("가");
                break;
		}*/
		
		switch (score / 10) {
		case 10:
		case 9: System.out.println("수"); break;
		case 8:  System.out.println("우"); break;
		case 7:  System.out.println("미"); break;
		case 6:  System.out.println("양"); break;
		default: System.out.println("가");
		}

	}

}
