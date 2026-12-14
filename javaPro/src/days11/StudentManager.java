package days11;

import java.io.IOException;
import java.util.Scanner;

public class StudentManager {

// int n;
// int [] m = new int[30];
	
// public Student student = new Student();
	
	//클레스 배열
	//필드(fidlds)
	//public 자료형[] 배열명    = new[배열크기]
	public Student [] students = new Student[30];
	public int index = 0; 
	public char con = 'y';

	//메서드(methods)
	//1. 학새입력 메서드
	public void inputStudnts() throws IOException {
		Scanner scanner = new Scanner(System.in);
		
		String name;
		int kor, eng, mat, tot;
		double avg;
		int rank;
		
		do {

			System.out.printf(">[%d] 학생이름 입력: ", index+1);
			name = scanner.next();

			System.out.print("> 국어점수 입력: ");
			kor = scanner.nextInt();
			
			System.out.print("> 영어점수 입력: ");
			eng = scanner.nextInt();
			
			System.out.print("> 수학점수 입력: ");
			mat = scanner.nextInt();
			
			// 총점 , 평균 계산
			tot = kor + eng + mat;
			

			avg = (double)tot / 3;
			
			// Student 클래스 객체에 저장
			Student student = new Student();
			student.no = index +1;
			student.name = name;
			student.kor = kor;
			student.eng = eng;
			student.mat = mat;
			student.tot = tot;
			student.avg = avg;
		
			// student 클래스 배열에 저장
			students [index] = student;

			index++;

			// 입력 계속?  y/n
			System.out.print("> 입력 계속: ");
			con =(char)System.in.read();
			System.in.skip(System.in.available()); // 엔터 13,10 제거
		} while (con == 'Y' || con == 'y');
		
	}
	//2, 학생 등수처리 메서드
	public void processrank() {
		for (int i = 0; i <= index; i++) {
			students[i].rank = 1;
			for (int j = 0; j <= index; j++) { 
				if(students[i].tot < students[j].tot) { 
					students[i].rank ++;
				}
			}
		}
			
	}
	//3. 학생 출력 메서드
public void outputStudents() {
	System.out.printf("[입력받은 학생수: %d명]\n", index);      
	for (int i = 0; i < index; i++) {
		Student student = students[i];
		System.out.println(student.getStudentInfo());
	}
		
	}
}
