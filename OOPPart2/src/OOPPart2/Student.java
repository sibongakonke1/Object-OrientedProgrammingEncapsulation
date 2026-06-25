package OOPPart2;

public class Student {
	private String name;
	private int age;
	private String course;
	
	
	public void setName(String name) {
		this.name=name;
	}
	public void setAge(int age){
		this.age=age;
	}
	public void setCourse(String course) {
		this.course=course;
	}

	public String getName(){
		return name;
	}
	
	public int getAge(){
		return age;
	}
	 
	public String getCourse(){
		return course;
	}
		
	public static void main(String[] args) {
		Student details=new Student();
		details.setName("Sarah");
		details.setAge(21);
		details.setCourse("Computer Science");
		
		System.out.println("Student name: "+details.getName());
		System.out.println("Age: "+details.getAge());
		System.out.println("Course: "+details.getCourse());
		
	}	
}
