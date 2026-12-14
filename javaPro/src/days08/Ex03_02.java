package days08;

import java.sql.Date;

public class Ex03_02 {

	//주민 등록번호로 부터 나이 계산해서 출력(한국식, 미국식)
	public static boolean main(String[] args) {

		  Date d = new Date(0);
	      // 오늘
	      int currentMonth = d.getMonth()+1 ;
	      int currentDay = d.getDate();
	      
	      // 생일
	      String rrn = null;
		  int birthMonth = Integer.parseInt( rrn.substring(2, 4) );// 4
	      int birthDay = Integer.parseInt( rrn.substring(4, 6) );    // 12
	      
	      if (  birthMonth < currentMonth  || (birthMonth == currentMonth && birthDay<=currentDay)  ) {
	         return true;
	      } else {
	         return false;
	      }
	}    
	      
	   }