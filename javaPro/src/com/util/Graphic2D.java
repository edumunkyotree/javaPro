package com.util;

public class Graphic2D {

	public static void drawLine(int n) {
		System.out.print("=");//선 긋는 특정작업 100줄가정
		for (int i = 1; i <= n; i++) {
			System.out.print("-");
		}
		System.out.println("=");
	}


	//매서드 선언
	public static void drawLine() {
		System.out.println("=----------=");//선 긋는 특정작업 100줄가정
	}
}
