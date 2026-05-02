package oops;

import java.util.Scanner;

interface Bank
{
	void accountDetails(String Details);
	void balanceAmount(int Balance);
	void withdraw(int Amount);
	void deposit(int Amount);
}

class SBI implements Bank

{   static String bankName="SBI";
	int Balance = 80000;
	long AccNo;
	String BankName;
	Scanner sc=new Scanner(System.in);
	public static final int PIN = 333777;
	

@Override
public void accountDetails(String Details)
{
	System.out.println("Enter Name and Account Number");
	String Name= sc.next();
	AccNo= sc.nextLong();
	BankName= sc.next();
	System.out.println("Account Holder Name:" + Name+ "Account Number:" +AccNo+ "Bank Name:" +BankName);
	
}

@Override
public void balanceAmount(int Balance) {
	
	System.out.println("Enter Balance Amount");
	int Bal = sc.nextInt();
	System.out.println("Balance Amount:" + Balance);
	
}
@Override
public void withdraw(int Amount) {
	
	if(Balance >= Amount)
	{
		Balance = Balance - Amount;
		System.out.println("Withdrawal:" + Amount);
		int Withdrawal= sc.nextInt();
		System.out.println("Remaining Balance:" + Balance);
		}
	
	else {
		System.out.println("Insufficient Balance");
	}
}


@Override
public void deposit(int Amount) {
	
	Balance = Balance + Amount;
	System.out.println("Deposited Amount:" + Amount);
	int DepositAmt= sc.nextInt();
	System.out.println("Current Balance:" + Balance);
   }

}

public class BankApplication {

	public static void main(String[] args) {
		SBI ob = new SBI();
		char c;
		do{
			
		Scanner sc=new Scanner(System.in);
			System.out.println("Enter your operation 1.accountDetails 2. Balance 3. Deposit 4. Withdraw ");
		int ch=sc.nextInt();
		switch(ch)
		{
		case 1: ob.accountDetails("Angelina");
		break;
		case 2: ob.balanceAmount(80000);
		break;
		case 3: ob.deposit(50000);
		break; 
		case 4: ob.withdraw(30000);
		break;
		default: System.out.println("Invalid choice");
		}
		System.out.println("Do you want to continue? y/n");
		c=sc.next().charAt(0);
		} while (c=='y' || c=='Y');
		  
			 
		}
}	
	
  


		  
		
	





