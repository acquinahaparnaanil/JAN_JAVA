package javaconstructor;

public class BankAccount {
	int AccountNumber;
	String HolderName;
	int BalanceAmount;
	
	public BankAccount(int AccountNumber, String HolderName, int BalanceAmount)
	{
		this.AccountNumber = AccountNumber;
		this.HolderName = HolderName;
		this.BalanceAmount = BalanceAmount;
	}

	 public void display()
	 {
		 System.out.println("AccountNumber =" +AccountNumber);
		 System.out.println("HolderName =" +HolderName);
		 System.out.println("BalanceAmount =" +BalanceAmount);
	 }
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BankAccount Account1= new BankAccount(110012345,"Avaneeth",50000);
		Account1.display();
		BankAccount Account2= new BankAccount(110012346,"Devdath",45000);
		Account2.display();
		BankAccount Account3= new BankAccount(110012347,"Gouri",45000);
		Account3.display();
	}

}
