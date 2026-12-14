package days07;

public class Ex03_2 {

	public static void main(String[] args) {

//		System.out.println("*");
//		System.out.println("**");
//		System.out.println("***");
//		System.out.println("****");
//		System.out.println("****");
//		System.out.println("***");
//		System.out.println("**");
//		System.out.println("*");
		

		for (int i = 1; i <= 4; i++) {
			for (int j = 1 ; j <= i ; j++) {//별(열)갯수 
				System.out.print("*");
				
			}
			System.out.println();
		}
	
		// i+j=5
		// j = 5-i
		for (int i = 1; i <= 4; i++) {
			for (int j = 1 ; j <= 5-i ; j++) {//별(열)갯수 
				System.out.print("*");
				
			}
			System.out.println();
		}
	
	}

}
