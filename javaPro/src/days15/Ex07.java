package days15;

public class Ex07 {
/*
 * [인터페이스]
 * 1. 역할
 *  1) 두 객체를 연결하는 역할
 *  2) 다형성 구현하는 주된 기술
 * 2. 선언하는 형식
 *  [pubiic] interface 인터페이스명{
 *  // 구성요소
 *  1) 상수 필드
 *  2) 추상 매서드
 *  3) 디폴트 (default) 메소드
 *  4) 정적(strtic)메소드
 *  }
 *  3. 구현 클래스 ?
 */
}

interface Ilotto{
	
	public abstract static void printLottoNumbers1(int[][] lotto);
	void   generateOneLottoNumbers(int[] lotto);
	boolean    isDuplicateLottoNumber(int [] lotto, int n,int index);
	void    printOneLottoNumbers(int[] lotto);
	void   printLottoNumbers(int[][] lotto);
	 
}

class LottoGame {
	
      
 }