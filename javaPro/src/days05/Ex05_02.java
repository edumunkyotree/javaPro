package days05;

import java.io.IOException;

public class Ex05_02 {

	public static void main(String[] args) throws IOException {
		
		int lineNumber = 1;
		
		for (int i = 0; i <= 255; i++) 
		{
			if( i % 10 == 0) System.out.printf("%d: ",lineNumber);
			System.out.printf("[%c]", i);
			if( i % 10 == 9) 
				System.out.println();//한줄에 10개씩출력
			    //라인번호가 10의 배수라면 멈춤
			if(lineNumber % 10 == 0 ) { 
				System.out.println("> 엔터를 치면 진행합니다.");
				System.in.read();
				System.in.skip(System.in.available());
			}
				}
		
	}

}
