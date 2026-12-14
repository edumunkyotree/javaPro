package days06;

import java.util.Arrays;

public class EX06_03 {

	public static void main(String[] args) {

		int [] lotto = new int[6];
		
		boolean isDuplicate = false;
		
		int index = 0;
		int n = (int)(Math.random()*45)+1;
		lotto[index++] = n;
		System.out.println(Arrays.toString(lotto));
		
		while(index <= 5);
		
		do {
			isDuplicate = false;
			
		} while (isDuplicate);
		n = (int)(Math.random()*45)+1;
		for (int i = 0; i < index; i++) {
			if(lotto[i] == n) {
				isDuplicate = true;
				break;
			}
			
		}
		
		lotto[index++] = n;
		System.out.println(Arrays.toString(lotto));
		
		

	}

}
