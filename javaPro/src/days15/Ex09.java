package days15;

import java.awt.Point;

import days15.DropShip.Repairable;

public class Ex09 {

	public static void main(String[] args) {
		// 인터페이스와 
		
	}//main

}//class

abstract class Unit{
	
	//필드
	Point p; // 현재 유닛의 위치int x, y;
	int currentHP; // 현재 유닛의 체력
	//생성자
	//매서드
}

//땅, 하늘, 바다 유닛 구별 용도
class AirUnit extends Unit{
	
}
class GroundUnti extends Unit{
	
}
// 움직이는 기능이 있는
interface Movable{
	void move(int x, int y);
}

//
interface Attackable{
	void attake(Unit unit);// 매개 면수 다형성
}
// 인터페이스 끼리 상속가능하고, extends 키워드
// 인터페이스 다중 상속 가능
interface Fightable extends Movable, Attackable{
	
}

abstract class Fighter implements Fightable
{
	
}//fighter class
//탱크유닛
class Tank extends GroundUnti implements Fightable, Repairable {

	public void repair(Repairable target) {
		
	}
	
	@Override
	public void move(int x, int y) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void attake(Unit unit) {
		// 포 기관총 기능을 구현
		
	}
	
	
}
// 기본 보병 유닛
class Marine extends Unit implements Fightable, Repairable{

	@Override
	public void move(int x, int y) {
		// 행군 기능 구현
		
	}

	@Override
	public void attake(Unit unit) {
		// 총개인 화기 기능 구현
		
	}
	
}
// 수송 유닛
class DropShip extends AirUnit implements Movable {

	@Override
	public void move(int x, int y) {
		// 탱트, 보병 태워서 수송 가능
		
	}
interface Repairable{
	
}
}
abstract //SCV유닛 : 건축 기능, 수리
class SCV extends GroundUnti implements Fightable, Readable  {

	public void repair(Repairable target) {
		if (target instanceof Tank) {
			Unit u = (Unit) target;
			
		}else if (target instanceof Tank) {
			Tank t = (Tank) target;
			
		} else {

		}
	}
	@Override
	public void move(int x, int y) {
		// 
		
	}
	
}


