package OOPPart2;

/*These set of exercises are practice exetises that I decide to use to demonstrate my understanding of Exercises.
 * They consist of private attributes.
 * Using getters and setters.
 * using this key word
 * On some classes, initializing private attributes using a constructor.
 * These set of exercises do no include exception handling as yes 
 */

public class EncapsulationPractice {
	private String name;
	private int age;
	
	
	public void setNmame(String name) {
		this.name=name;		
	}	
	public void setAge(int age) {
		this.age=age;		
	}
	
		
	public String getName() {
	return name;			
	}   
	
	public int getAge() {
		return age;
	}
			
	public static void main (String[] args) {
		EncapsulationPractice details= new EncapsulationPractice();
		details.setNmame("'Konke");
		System.out.println("Hi, my name is "+details.getName());	
		details.setAge(27);
		System.out.println("I am " +details.getAge()+"years old");	
	}

}
