package days12;

public class Save {
	
	//생성자
	public Save() {
		System.out.println("> 디폴트 생성자 호출됨.");
	}
	public Save(String n, int m, double r) {
		System.out.println(">  생성자3 호출됨.");
		name = n;
		money = m;
		rate = r;
	}
	//필드
	//인스턴스
	private String name;  //예금주
	private int money;    //예금액
	//클래스 변수, static 필드, 정적 필드, 공유(shared) 변수
	
	static double rate;  //이자율
	public static char[] getRate;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMoney() {
		return money;
	}
	public void setMoney(int money) {
		this.money = money;
	}
	

	public static double getRate() {
		return rate;
	}
	public static void setRate(double rate) {
		Save.rate = rate;
	}
	
	//getter, setter
	public void dispSave() {
		System.out.printf(" >예금주: %s, 예금액: %d, 이자율 : %.2f\n", name, money, rate);
	}
	
}
