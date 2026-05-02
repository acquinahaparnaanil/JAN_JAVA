package controlstmts;

public class nestedif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int age= 25, weight= 65;
		if (age>=18) {
			if(weight>55) {
				System.out.println("Eligible for Blood Donation");
				}
			else {
				System.out.println("Ineligible due to low weight");
			}
		}	 
		else {
			System.out.println("Ineligible due to age");
		}
			}
		
	}


