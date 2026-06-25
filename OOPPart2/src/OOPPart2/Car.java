package OOPPart2;

public class Car {
	private String brand;
	private String model;
	private int year;
	
	
	public void setBrand(String brand){
		this.brand=brand;		
	}

	public void setModel(String model){
		this.model=model;
	}
	
	public void setYear(int year) {
		this.year=year;
	}
		
	public String getBrand(){
		return brand;
	}
	
	public String getModel(){
		return model;
	}
	
	public int getYear(){
		return year;
	}
		
	public static void main(String[] args){
		Car details= new Car();
		details.setBrand("Range Rover");
		details.setModel("Discover");
		details.setYear(2026);
		System.out.println("Car Brand: "+details.getBrand());
		System.out.println("Model: "+ details.getModel());
		System.out.println("Year: "+details.getYear());
		
	}	
	
}
