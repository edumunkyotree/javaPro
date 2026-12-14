package days11;

import days10.Ex05;

public class EX44 {

	public static void main(String[] args) {

		int x = 10;
		int y = 20;
		
		System.out.printf("[1] x =%d, y = %d\n ", x, y);
		
		Ex05 ex = new Ex05 ();
		ex.swapXY(x, y);
		
		System.out.printf("[2] x = %d, y = %d\n", x, y);

		
	}
	public void swapXY(int x, int y ) {
		System.out.printf("[s-1] x = %d, y = %d\n", x, y);
		int temp = x;
		x = y;
		y = temp;
		System.out.printf("[s-2] x = %d, y = %d\n, x, y");
	}
}
/*
public static void main(String[] args) {
Person p1 = new  Person();
p1.name = "누렁이";
p1.age = 20;


}
class Person{
//필드
String name;
int age;

//aptjem
void dispInfo() {
	System.out.printf("> 이름%s, 나이:%d\n", name, age);
}*/