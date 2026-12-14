package days08;

public class Ex02 {

	public static void main(String[] args) {

		String card = "7655-8988-9234-5677";
		//****-8988-9234-5677
		//7655-****-9234-5677
		//7655-8988-****-5677
		//7655-8988-9234-****
		String [] cardArr = card.split("-");
		
		int index =(int) (Math.random()*cardArr.length);
		
		cardArr[index] = "****";
		
//		System.out.printf( "%s-%s-%s-%S\n", cardArr [0], cardArr [1], cardArr [2], cardArr [3] );
		System.out.printf("%s", String.join("-", cardArr));
	}

}
