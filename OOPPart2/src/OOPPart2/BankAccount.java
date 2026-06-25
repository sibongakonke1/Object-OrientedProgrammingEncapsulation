package OOPPart2;

/*These set of exercises are practice exercises that I decide to use to demonstrate my understanding of Exercises.
 * They consist of private attributes.
 * Using getters and setters.
 * using this key word
 * On some classes, initializing private attributes using a constructor. 
 */




public class BankAccount {
	private String accountHolder;
	private int balance;
	
	
	public void setAccounHolder(String accountHolder) {
		this.accountHolder=accountHolder;
	}

	public void setBalance(int balance) {
		this.balance=balance;
	}
	
	public String getAccounHolder() {
		return accountHolder;
	}
	
	public int getBalance(){
		return balance;
	}
	
	
	public static void main (String[] args){
		BankAccount details= new BankAccount();
		details.setAccounHolder("John");
		details.setBalance(70000);
		System.out.println("Accoun holder: "+ details.getAccounHolder());
		System.out.println("Bank balance: R"+details.getBalance());		
		
	}
		
}

