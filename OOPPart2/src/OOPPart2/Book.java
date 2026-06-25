package OOPPart2;

public class Book {
	private String title;
	private String author;
	
	
	public void setTitle(String title) {
		this.title=title;	
	}
	
	public void setAuthor(String author) {
	this.author=author;
	}
	
	public String getTitle(){
		return title;
	
	}
	
	public String getAuthor(){
		return author;
	}
	
		public static void main (String[] args) {
		Book details=new Book();
		details.setTitle("The Alchemist");
		details.setAuthor("Paulo Coelho");
		System.out.println("The title of the book is: "+details.getTitle());
		System.out.println("Ït was written by "+details.getAuthor());		
	}
		
}
