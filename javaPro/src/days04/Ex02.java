package days04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex02 {

	public static void main(String[] args) throws NumberFormatException, IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		/*[1]
		int a =100;
		int b;
		
		System.out.print("b 입력:");
		b = Integer.parseInt( br.readLine());
		
		System.out.println(a == b ? "같다": "다르다");
		*/
		//[2]문자열 (이름) 입력받아서 빅 ...
		//(암기) 두 문자열을 비교할 때는   == X , equals() 메서드 비교해야된다
		
		String a = "임문교";
		String b;
		
		System.out.print("b 입력:");
		b = br.readLine();
		
		System.out.println(a.equals(b) ? "같다": "다르다");
		
		
		
		
		
		
		
	}

}
