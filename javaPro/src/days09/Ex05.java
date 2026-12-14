package days09;

import java.util.Iterator;

public class Ex05 {

	public static void main(String[] args) {
/*
		int [] m = new int[8];
		
		//1차원 배열의 크기
		System.out.println( m.length);
		
		for (int i = 0; i < m.length; i++) {
			System.out.printf("m[%d]=%d", i , m[i]);
	*/		
			
		//2 차원 배열	
			
		int[][] m = new int[4][2];
		// 배열의 크기
		System.out.println(m.length);//4행크기
		
		System.out.println(m[0].length);// 2 각 행의 열 크기
		System.out.println(m[1].length);//
		System.out.println(m[2].length);//
		System.out.println(m[3].length);//
		
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				System.out.printf("m[%d][%d]=%d", i, j, m[i][j]);
						
						
				
			}
			System.out.println();
		}
		

	}

}
