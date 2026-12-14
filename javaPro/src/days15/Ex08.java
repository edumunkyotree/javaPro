package days15;
// 인터페이스 끼리도 상속이 가능하다
// 다중 인터페이스 상속도 가능하다
public class Ex08 {

	public static void main(String[] args) {

		

	}// main

}// class

interface  IA{
	public abstract void test1();
	void test2();
}

interface IB extends IA{
	void test3();
	
}
interface IC{
	void test4();
}

class Test implements IB, IC{

	@Override
	public void test1() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void test2() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void test4() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void test3() {
		// TODO Auto-generated method stub
		
	}
	
}