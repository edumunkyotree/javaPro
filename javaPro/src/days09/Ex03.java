package days09;

import java.util.Arrays;

// 정렬(sort) : 특정기준에 맞게 데이터를 열거하는 알고리즘. 오름차순([Asc]ending Sort), 내림차순([Desc]ending Sort)
public class Ex03 {

	public static void main(String[] args) {
/*
		int [] m = new int[5];
		m [0] = 3;
		m [1] = 5;
		m [2] = 2;
		m [3] = 4;
		m [4] = 1;
		*/
		
		//배열 초기화
		int [] m = {3, 5, 2, 4, 1};
		System.out.println(Arrays.toString(m));
		
		Arrays.sort(m);
		System.out.println(Arrays.toString (m));
		

	}//main

	
	private static void bubblesSort(int[] m) {
		for (int i = 0; i <= 3; i++) {// 행 갯수
			for (int j = 0; j <= 3-i; j++) {
				System.out.printf("%d-%d",j, j +i);
				if (m[j] > m[j+1]) {
					
					System.out.printf("***");
					int temp = m[j];
					m[j] =m[j+1];
					m[j+1] =temp;
					
					
				}
				System.out.println(Arrays.toString(m));
			}
			System.out.println();
		}
	}
	
}//class 
