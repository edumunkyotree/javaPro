package days06;

import java.util.Arrays;

public class Ex04_04 {

	public static void main(String[] args) {

		int [] scores =new int[20];
		
		//0.0 <= double Math.rendom()*100 <101
		//System.out.println((int)0.9);
		//0 <= int Math.random()*101 <101
		
		//System.out, println( (int)(math.random()*101));
		
		
		
		for (int i = 0; i < scores.length; i++)
		System.out.println(Math.random()*101); 
		//System.out.printf("scores[%d]=%d\n", i, scores[i]);
		
		{
		/*
		for (int i = 0; i < scores.length; i++) {
			System.out.printf("scores[%d]=%d\n", i, scores[i]);
			*/
		}
		
		//scores 배열출력
		//배열을 상ㅇ하기 쉽도록 기능을 구현한 물건(클레스): arrays 클레스
		System.out.println(Arrays.toString(scores));
		
		int max = scores[0];
		for (int i = 1; i < scores.length; i++) {
			max = Math.max(max,  scores[i]);
			
		}
		System.out.println(Arrays.toString(scores));
	}

}
