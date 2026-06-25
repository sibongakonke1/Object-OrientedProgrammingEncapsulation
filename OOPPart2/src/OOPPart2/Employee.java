package OOPPart2;

public class Employee {
	private String employeeName;
	private int salary;
	
	
	public void setEmployeeName(String employeeName){
		this.employeeName=employeeName;
	}
	
	public void setSalary(int salary){
		this.salary=salary;
	}

	public String getEmployeeName(){
		return employeeName;			
	}
	
	public int getSalary() {
		return salary;
	}
	
	
	public static void main (String[] args) {
		Employee details=new Employee();
		details.setEmployeeName("Johm");
		details.setSalary(25000);
		System.out.println("Employee: "+details.getEmployeeName());
		System.out.println("Salary: R"+details.getSalary());		           
	}
	
}
