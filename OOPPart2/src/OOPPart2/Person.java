package OOPPart2;

public class Person {
	private String name;
	private int age;
	
	public void setName(String name) {
	this.name=name;	
	}

	public String getName(){
		return name;
	}
	
	public void setAge(int age){
		this.age=age;
	}
	
	public int getAge(){
		if(age<0){
			 System.out.println("The entered age is invalid, try a greater age"); 
			 return age;

		}
			else if(age>120) { 
				System.out.println("The age entered is invatind, try a smaller age");	
				return age;
			}
			else return age;
		}	

	public static void main (String[] args) {
			Person details= new Person();
			details.setName("Angel");
			details.setAge(-5);
			System.out.println("Namee:  "+details.getName());
			System.out.println("Age: "+ details.getAge());
		
	}
	


}
