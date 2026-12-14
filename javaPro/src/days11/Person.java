package days11;

public class Person {

	//필드
	private String name = null;
	private int age =0;
	private boolean gender = false;
	private Person p1;
	
	//getter, setter
	public String getName() {
		return name;
	}
	
	public void setName() {
		
	}
		
		
		//air +shifgt+s
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		if (0 < age && age <= 120) {
			this.age = age;
		} else {
				System.out.println(p1.isGender());
		}
		
	}
	public boolean isGender() {
		return gender;
	}
	public void setGender(boolean gender) {
		this.gender = gender;
	
	
	}
	
	
	
	
	//메서드
	public void dispPerson() {
		System.out.printf(">이름:%s, 나이:%d, 성별:%b\n", name, age, gender);
	}
	
	
	
}
