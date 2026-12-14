package days03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex09 {

	public static void main(String[] args) throws NumberFormatException, IOException {
     // 국어 점수를 저장할 변수 선언
		
		int kor;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("국어 점수 입력:");
        
		String num;
		try {
			num = br.readLine();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		kor = Integer.parseInt(br.readLine());
        System.out.println(kor);
        
		
		

	}

}
