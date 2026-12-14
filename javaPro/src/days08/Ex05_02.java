package days08;

public class Ex05_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int money = 125760;	
		int unit = 50000;  //int [] unit ={50000, 10000, 5000, 1000, 500, 100, 050, 10, 5, 1};
		                   //화폐단위
		boolean sw = false; // 스위치 변수
		int num = 0;
		while (unit >= 1) {
			// System.out.println(unit);
			num = money / unit;
			System.out.printf("%d원: %d 개\n", unit, num );
			money %= unit;
			unit /= sw ? 2 :5 ;
			sw = !sw;
		}
	}

}
