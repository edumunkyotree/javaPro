package days15;

public class Ex05 {

	public static void main(String[] args) {

//		업캐스팅, 매개변수 다혀엉 개념 설명..
//		StringBuffer seq = new StringBuffer();
//		StringBuffer sb = new StringBuffer(seq);


		// 추상 클래스 Piayer는 객체를 생성할 수 없기 때문에 에러 발생
//		Player playet = new Player();
		
//		Player playet = new CDPayer();
	}

}

// 추상 클래스 선언
abstract class Player{ //선수, 연주자, 참가자, [재생 장치]
	
	// 필드
	boolean pause; // 작동중지
	int currnetPos; // 현재위치
	
	//디폴트 생성자
	public Player() {}
	
	//메서드
	
	abstract void play(int pos);
	abstract void stop();
	
}
abstract class AudioPiyer extends Player{

	@Override
	void play(int pos) {
		System.out.println(" 추상 메서드 play를 재정했다.");

		
	}
	
}

//class CDPlayer extends AudioPlayer{
	
	
	
