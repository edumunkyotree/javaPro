package days13;

import days12.Point;

//상속관계 : A클레스    ->  B클레스
//         필드          A필드, 메서드
//         메서드        B필드, 메서드

//        부모틀레스       자식클레스
//        super클레스     sub클레스

public class Ex07 {

	public static void main(String[] args) {
		Point3D p1 = new Point3D(1,2,3);
		p1.dispPoint3D();
		
		Point3D p2 = new Point3D(100,200,300);
		p2.dispPoint3D();
		
		p1.dispPoint3D();
		p2.dispPoint3D();
		

	}

}
