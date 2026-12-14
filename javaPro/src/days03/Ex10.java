package days03;

import java.awt.image.DataBufferDouble;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex10 {

	public static void main(String[] args) throws IOException {
		String name;
		int kor, eng = 0, mat = 0, tot;
		double avg;
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.print("1.이름입력:");
		name = br. readLine();
		System.out.print("2.국어입력:");
		kor = Integer.parseInt(br.readLine());
		System.out.print("2.영어입력:");
		kor = Integer.parseInt(br.readLine());
		System.out.print(".수학어입력:");
		kor = Integer.parseInt(br.readLine());
		tot = kor + eng + mat;
		
		avg = (double)tot / 3;
		
		
		System.out.printf("이름: %s, 국어:%d, 영어:%d, 수학: %d\n", name, kor, eng, mat, tot, avg);
		
		
		
		
		
		

	}

}
