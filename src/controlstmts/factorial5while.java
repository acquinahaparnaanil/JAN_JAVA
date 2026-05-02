package controlstmts;

public class factorial5while {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
		int num=5;
		int fact =1;
		
		for(int i=1; i<= num; i++)
		{
			fact = fact* i;
			
			
		}
		System.out.print("Factorial=" + fact);
	}

}
