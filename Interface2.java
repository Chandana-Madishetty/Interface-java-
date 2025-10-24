package interfacepack;

// multiple inheritance using interfaces
interface Account {
	void createAccount(String cname, long accno, double balance);

	void printAccount();
}

interface Transcations {
	void deposit(double amount);

	void withdraw(double amount);
}

class Bank implements Account, Transcations {
	// variables are created in sub class not in super class in interfaces
	private String cname;
	private long accno;
	private double balance;

	@Override
	public void deposit(double amount) {
		balance += amount;
		System.out.println("Amount deposit to " + accno + " is : " + amount);
	}

	@Override
	public void withdraw(double amount) {
		balance -= amount;
		System.out.println("Amount withdraw from " + accno + " is : " + amount);

	}

	@Override
	public void createAccount(String cname, long accno, double balance) {
		this.cname = cname;
		this.accno = accno;
		this.balance = balance;
		System.out.println("Account Created...");

	}

	@Override
	public void printAccount() {
		System.out.println("CName:" + cname + " AccNo:" + accno + " Balance:" + balance);

	}

}

public class Interface2 {

	public static void main(String[] args) {
		//creating the sub class variable to access all the variables
		Bank acc = new Bank();
		acc.createAccount("Raju", 102 , 1000.00);
		acc.deposit(20000.00);
		acc.withdraw(1000.00);
		acc.printAccount();

	}

}
