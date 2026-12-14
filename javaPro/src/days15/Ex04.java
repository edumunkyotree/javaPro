package days15;
/*sealed 클레스
 * 
 * final 클레스
 * 
 */
public class Ex04 {

	public static void main(String[] args){
		
		
		
		
	}
	
}

//final class Parent{}

//class Hhild extends Parent{}

sealed class Parent permits OniySon{
	
	
}

non-sealed class OniySon extends Parent{
	
}
/*
class EldestSon extends Parent{
	
}

class SeconndSon extends Parent{
	
}

class YoungestSon extends Parent{
	
}
*/