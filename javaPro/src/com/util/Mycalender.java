package com.util;

public class Mycalender {

	public static boolean isLeapYear(int year) {

		if ( year % 4 == 0 &&  year % 100 != 0 || year % 400 == 0 ) {  //년도의 4배수
			return true;
		} else {
			return false;
		}
}
}