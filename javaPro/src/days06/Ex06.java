package days06;

import java.util.Scanner;

public class Ex06 {

	public static void main(String[] args) {
//(Rock Paper Scissors : 가위 바위 보)
		
		Scanner scanner = new Scanner(System.in);
		
		int computer, user;
		
		computer = (int)(Math.random() * 3) + 1;
		
		System.out.print("> 사용자 가위(1)/바위(2)/보(3) 선택: ");
		
		user = scanner.nextInt();
		
		String [] rpsArr = new String[3];
		rpsArr[0] = "가위";
		rpsArr[1] = "바위";
		rpsArr[2] = "보";
		
//		System.out.printf("컴퓨터%d, 사용지"+ ": %d\n", computer, user);
		System.out.printf("컴퓨터%s, 사용지"+ ": %s\n", rpsArr [computer-1], rpsArr[user-1]);
		
		switch(computer - user) {
		case 0:
			 System.out.println(" 무승부");
			 break;
		case 1:	 
			 System.out.println(" 컴퓨터 승리");
			 break;
		case -2:	 
			 System.out.println("컴퓨터 승리");
			 break;
		case -1:	 
			 System.out.println("사용자 승리");
			 break;
		case 2:	 
			 System.out.println("사용자 승리");
			 break;
			 
		}

	}

}
