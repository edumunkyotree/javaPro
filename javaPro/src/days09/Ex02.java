package days09;

import java.io.IOException;
import java.util.Iterator;
import java.util.Scanner;

/**
 * @author kenik
 * @date 2026. 12. 3. 오전 10:26:28
 * @subject 한 반에 30명의 학생
 * @content 이름,국,영,수을 입력
 *          총점, 평균을 계산
 *          등수 처리까지하는 코딩.
 */
public class Ex02 {

	public static void main(String[] args) throws IOException {
		Scanner scanner = new Scanner(System.in);

		String name;
		int kor, eng, mat, tot;
		double avg;
		int rank;
		
		final int STUDENT_COUNT = 30;
		// 사우
		//대문자 선언
		String [] names = new String[STUDENT_COUNT];
		int [] kors = new int[STUDENT_COUNT];
		int [] engs = new int[STUDENT_COUNT];
		int [] mats = new int[STUDENT_COUNT];
		int [] tots = new int[STUDENT_COUNT];
		int [] ranks = new int[STUDENT_COUNT];
		double [] avgs = new double[STUDENT_COUNT];

		int index = 0; 
		char con = 'y';

		do {

			System.out.print("> 학생이름 입력: ");
			name = scanner.next();
			names[index] = name;
			System.out.print("> 국어점수 입력: ");
			kor = scanner.nextInt();
			kors[index] = kor;
			System.out.print("> 영어점수 입력: ");
			eng = scanner.nextInt();
			engs[index] = eng;
			System.out.print("> 수학점수 입력: ");
			mat = scanner.nextInt();
			mats[index] = mat;

			// 총점 , 평균 계산
			tot = kor + eng + mat;
			tots[index] = tot;

			avg = (double)tot / 3;
			avgs[index] = avg;

			index++;

			// 입력 계속?  y/n
			System.out.print("> 입력 계속: ");
			con =(char)System.in.read();
			System.in.skip(System.in.available()); // 엔터 13,10 제거
		} while (con == 'Y' || con == 'y');
		
		//등수처리 코딩 추가
		for (int i = 0; i <= index; i++) {
			ranks[1] = 1;
			for (int j = 0; j <= index; j++) {
				if(tots[i] < tots[j]) {
					ranks[i] ++;
				
			}
				
			}
			
		}

		
		//학생 정보 출력
		System.out.printf("[입력받은 학생수: %d명]\n", index);      
		for (int i = 0; i < index; i++) {
			System.out.printf(
					"[%d]번 이름: %s, 국어: %d, 영어: %d, 수학: %d, 총점: %d, 평균: %.2f, 등수:%da\n"
					, i+1
					, names[i]
							, kors[i]      
									, engs[i]      
											, mats[i]
													, tots[i]      
															, avgs[i]  
																	,ranks[i]
					);
		}

		System.out.println(" end.");

	} // main

} // class

