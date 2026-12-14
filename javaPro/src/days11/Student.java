package days11;

public class Student {

	// 필드(gields)
	public int no; // 학생
	public String name;
	public int kor, eng, mat, tot, rank;
	public double avg;
	
	//메서드(methods)
	public String getStudentInfo() {
		return String.format("[%d]\t%s\t%d\t%d\t%d\t%d\t%.2f\t%d"
	            , no, name, kor, eng, mat, tot, avg, rank);
	}

}
