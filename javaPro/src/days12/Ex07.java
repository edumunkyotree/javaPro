package days12;

import java.util.Iterator;

//가변길이 매개변수
public class Ex07 {

	public static void main(String[] args) {
		Ex07 obj = new Ex07();

		System.out.println( obj.sum(1, 2));
		System.out.println( obj.sum(1, 2));
		
		int [] x = {3,1,4,2,5,3,4};
		System.out.println(obj. sum(x));
		
		
		
	}

	public int sum (int ... m) {
		int result =0;
		for (int i = 0; i < m.length; i++) {
			result += m[i];

		}
		return result;
	}
	
	
	/*
	public int sum (int a, int b) {
		return a + b;
	}
	public int sum (int a, int b, int c) {
		return a + b +c;
	}
	public int sum (int [] m) {
		int result =0;
		for (int i = 0; i < m.length; i++) {
			result += m[i];

		}
		return result;
	}*/



}
