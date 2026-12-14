package days06;

public class Ex04_03 {

	public static void main(String[] args) {
		// 5개 정수 중에 가장 큰값을 찾아서 출력
		int a=1, b=5, c=10, d=4, e=3;
		
		/* [1]
		int max = a > b ? a : b;
		max = max > c ? max : c;
		max = max > d ? max : d;
		max = max > e ? max : e;
		
		System.out.println(max);
		*/
		
		int max = Math.max(a, b);
		max = Math.max(a, b);
		max = Math.max(a, b);
		max = Math.max(a, b);
		
		System.out.println(max);
	}

}
