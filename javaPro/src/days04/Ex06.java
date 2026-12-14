package days04;

import java.awt.image.DataBuffer;
import java.awt.image.DataBufferDouble;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex06 {

	private static final int Intger = 0;

	public static void main(String[] args) throws NumberFormatException, IOException {


		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n;
		System.out.print(" > 정수(n) 입력:");
		n = Integer.parseInt( br.readLine() );
		
//		System.out.println( n );
		
		if ( n % 2 == 0) {
			System.out.println("Even Number");
		}
		if ( n % 2 != 0 ) {
			System.out.println("Odd Number");
		}
		System.out.println("end");
	}

}
