package Question1;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

 abstract class Bank {
	 protected String account_name;
	 protected double balance;

	public Bank(String account_name, double balance) {
		this.account_name = account_name;
		this.balance = balance;
	}
public abstract void deposit(double amount);
public abstract void withdraw(double amount);
public abstract double getbalance();
}
class Account extends Bank{
	private static final String FILE_NAME = "Bank.txt";
	public Account(String account_name, double balance) {
		super(account_name,balance);
	}
	public void deposit(double amount) {
		if (amount>0) {
			balance += amount;
			System.out.println("You have deposited: " + amount);
			logTransaction("Deposit", amount);
		} else {
			System.out.println("An Invalid amount was deposited try again");
		}
	}
	public void withdraw(double amount) {
		if (amount <= balance) {
			balance -= amount;
			System.out.println(amount + " Has been withdrawn");
			logTransaction("withdraw", amount);
		} else {
			System.out.println("Insufficient Funds");
		}
	}
	public double getbalance() {
		return balance;
	}
	private void logTransaction(String type, double amount) {
		try (FileWriter fw = new FileWriter(FILE_NAME, true);
			PrintWriter pw = new PrintWriter(fw)){
			pw.println(LocalDateTime.now()+ "-"+account_name+"-"+ type + ":" + amount + "- Balance"+ balance);
		}catch (IOException e){
            System.out.println("Error writing to file: " + e.getMessage());
		}
	}
}

public class Main{
	public static void main(String [] args) {
		Account myAcc = new Account("Thabani", 1000);
		System.out.println("The balance is: " + myAcc.getbalance());
		myAcc.deposit(1000);
		myAcc.withdraw(500);
		myAcc.withdraw(200000000);
		myAcc.deposit(-100);
		System.out.println("Your Final balance is: "+ myAcc.getbalance());
	}
}