package days05;

public class EX06_03 {

	public static void main(String[] args) {

/*
	      System.out.printf("%d*%d=%d\n", 2, 1, 2*1);
	      System.out.printf("%d*%d=%d\n", 2, 2, 2*2);
	      System.out.printf("%d*%d=%d\n", 2, 3, 2*3);
	      System.out.printf("%d*%d=%d\n", 2, 4, 2*4);
	      System.out.printf("%d*%d=%d\n", 2, 5, 2*5);
	      System.out.printf("%d*%d=%d\n", 2, 6, 2*6);
	      System.out.printf("%d*%d=%d\n", 2, 7, 2*7);
	      System.out.printf("%d*%d=%d\n", 2, 8, 2*8);
	      System.out.printf("%d*%d=%d\n", 2, 9, 2*9);
	      
	      for (int i = 1; i <= 9; i++) {
	         System.out.println(i);	
	      }
	      for (int d = 2; d <= 9; d++) {
	          for (int i = 1; i <= 9; i++) {
	             System.out.printf("%d*%d=%d\n", d, i, d*i);
	          }
	       }

	}

}
*/
	/*	
		for (int i = 2; i <= 9; i++) {
	         for (int j = 1; j <= 9; j++) {
	            System.out.printf("%d*%d=%02d ", i, j, i*j);
	         }
	         System.out.println(); // 개행
	      } */
		
		for (int i = 2; i <= 9; i++) {
	         for (int j = 1; j <= 9; j++) {
	            System.out.printf("%d*%d=%02d ", j, i, i*j);
	         }
	         System.out.println(); 
		}
	}
}