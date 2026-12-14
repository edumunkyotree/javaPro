package days13;

public class Ex05_02 {

	public static void main(String[] args) {
		Document doc1 = new Document();
		Document doc2 = new Document();
		Document doc3 = new Document();
		Document doc4 = new Document("자바문서 , tㅌt");
		Document doc5 = new Document();
		

	}

}

// 문서 클래스
class Document{

	static int count = 1; // 문서 번호 필드
	String fileName; // 문서 이름 필드
	
	// 디폴트 생성자
	Document(){
		this( String.format("Noname%d.txt",  count));
		
	}
	//생성자1
	Document(String fileName){
		this.fileName = fileName;
		System.out.printf("문서\"%s\"가 생성되었습니다.\n", this,fileName);
		
		
	}
}
