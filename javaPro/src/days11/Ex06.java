package days11;

import java.io.IOException;

//days09.Ex02.java.이코딩을 클래스를 사용해서 처리
//Student 클래스 :   한학생의 정보를 저장하는 클래스
//StudentManager 클래스 : 여허명의 학생을 관리하는 클레스 (학생 입력, 성적처리, 학생출력.)
public class Ex06 {

	public static void main(String[] args) throws IOException {

		StudentManager manager = new StudentManager();
		manager.inputStudnts();
		manager.outputStudents();	
	}

}
