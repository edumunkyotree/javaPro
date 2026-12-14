package days06;

public class Ex03_02 {

	public static void main(String[] args) {
		//10명의 학생의 이름을 저장할 배역(names)을 선언하세요
		
		//자료형 [] 배열(변수)명; new 자료형[배열크기]
		
		String [] names = new String[10];
		
		names[3] =  "임문교";
		
		System.out.println(names[3]);
		
		
		// 배열 크기를 알아올땐는 코딩 : 배열명. length
		System.out.println(names.length);
		
		//마지막 요소에 본인이름을 할당하고 출력하는 코딩을 하세요....
		int size = names.length;
		names[names.length-1] = "임문교";
		
		
				
		
		
	
		
		

		
	}

}
