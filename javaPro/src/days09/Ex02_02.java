package days09;

import java.util.Random;

public class Ex02_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  final int N = 30;

	        String[] names = new String[N];
	        int[] kors = new int[N];
	        int[] engs = new int[N];
	        int[] mats = new int[N];
	        int[] tots = new int[N];
	        int[] ranks = new int[N];
	        double[] avgs = new double[N];

	        Random rnd = new Random();

	        // 1. 가상 데이터 생성 (이름, 국/영/수 점수 0~100)
	        for (int i = 0; i < N; i++) {
	            names[i] = String.format("학생%02d", i + 1);
	            kors[i] = rnd.nextInt(101);
	            engs[i] = rnd.nextInt(101);
	            mats[i] = rnd.nextInt(101);
	        }

	        // 2. 총점, 평균 계산
	        for (int i = 0; i < N; i++) {
	            tots[i] = kors[i] + engs[i] + mats[i];
	            avgs[i] = tots[i] / 3.0;
	        }

	        // 3. 등수 계산 (나보다 총점이 높은 사람 수 + 1, 동점은 같은 등수)
	        for (int i = 0; i < N; i++) {
	            ranks[i] = 1;
	            for (int j = 0; j < N; j++) {
	                if (tots[j] > tots[i]) {
	                    ranks[i]++;
	                }
	            }
	        }

	        // 4. 출력
	        System.out.println("이름\t국어\t영어\t수학\t총점\t평균\t등수");
	        System.out.println("--------------------------------------------------------");
	        for (int i = 0; i < N; i++) {
	            System.out.printf("%s\t%d\t%d\t%d\t%d\t%.2f\t%d%n",
	                    names[i], kors[i], engs[i], mats[i], tots[i], avgs[i], ranks[i]);
	        }
	}

}
