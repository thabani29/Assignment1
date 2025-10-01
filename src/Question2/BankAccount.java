package Question2;
class InvalidBalanceException extends Exception{
	 private static final long serialVersionUID = 123456789L;


	public InvalidBalanceException(String message) {
		super(message);
	}
}

public class BankAccount{
	 private double balance;
	 public BankAccount(double initialBalance) {
		 this.balance = initialBalance;
	 }
	 public void withdraw(double amount) throws InvalidBalanceException{
		 if (amount > balance) {
			 throw new InvalidBalanceException("Withdrawal Failed:   Insufficient Funds");
		 } else {
			 balance -= amount;
			 System.out.println("withdrawal successful. Your balance is: $"+ balance);
		 }
	 }	 
public static void main(String[] args) {
	BankAccount acc = new BankAccount(5000);
	
	try {
		acc.withdraw(10000);
	} catch (InvalidBalanceException e) {
		System.out.println(e.getMessage());
	}
	try {
		acc.withdraw(250);
	} catch (InvalidBalanceException e) {
		System.out.println("Exception found: "+ e.getMessage());
	}
}
}
