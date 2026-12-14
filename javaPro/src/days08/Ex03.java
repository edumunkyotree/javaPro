package days08;

public class Ex03 {
	private static final String balue = null;

	//주민등록번호 
//1)성별, 2)생년월일,3)지역,4)지역,5)주민센터 등록한 순서,5)나이,6)내국인/외국인7)세기구분8)검증
	public static void main(String[] args) {
		
		String rrn = "701010-1111111";
		
		// 1) 701010-*******
		// 1) 701010-1******
//		String maskedRrn = toMaskedRRN(rrn , false //true );
//		System.out.println(maskedRrn);
		
	 
		
//		boolean gender = isGender(rrn);
//		System.out.println ( gender ? "남자" : "여자");
		String birthday = getBirthday(rrn);
		System.out.println(birthday);
	}

	private static String getBirthday(String rrn) {
		// "701010-1111111" -> "1970년 10월 10일"
		int centry = getCentry();
		int year = centry + Integer.parseInt(rrn.substring(0,2));
		int month = Integer.parseInt(rrn.substring(2,4));
		int day = Integer.parseInt(rrn.substring(4,6));
		
		return String.format("%d년 %d월 %d일", year, month,day);
	}

	private static boolean isGender(String rrn) {
		String ㅅ = rrn.substring( 7,8 );
		
		int centry = switch (ㅅ) {
		case "9", "0" -> 1800;
		
		
		case balue: {
			
		
			yield type;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + );
		}
//		return switch ( ㅅ ) {
//		case "9", "1", "3", "5", "7" -> true;
		
		
		{
		
/*		switch ( ㅅ ) {
		case"9" : case"1" : case"3" : case"5" : case"7" :
			return true;
		default:
			return false;
		}
		
		return false;
		*/
	}
	public static int getCentry(String.rrn) {
		
		
	}

	private static String toMaskedRRN(String rrn,boolean type) {
		
		if (type) {
			
			String [] rrnArr = rrn.split("-");
			return rrnArr[0] + "-*******";
		} else {
			String rrn8 = rrn.substring(0,8);
			return rrn8 + "******";

		}
		
		
		
//		System.out.println( maskedRrn);
	}

}
