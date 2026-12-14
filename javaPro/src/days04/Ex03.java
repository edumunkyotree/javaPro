package days04;

public class Ex03 {

	public static void main(String[] args) {

		// 기본형 -. 기능(메서드) 구현한 물건(클래스) : 래퍼(srapper)클래스
				// int rlqhsgud -> Integer 클래스
				
				int i = Integer.MAX_VALUE;
				System.out.println(Integer.MAX_VALUE);
				System.out.println(Integer.MIN_VALUE);
				
				
				
//				int i = 2147483647;
//				int j = i + 100;
//				System.out.println( j ); // -2147483549
				
				
//				int i = 2147483647;
//				int j = i - 1;
//				System.out.println( j ); // 21474836646
				
				int i1 = 2147483647;
				long j = i1 - 1L;
				System.out.println( j ); // 21474836646

	}

}
