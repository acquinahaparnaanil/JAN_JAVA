package pracq;

public class Fibinocci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n1=0, n2=1, n3;
		  System.out.print(n1 + " " + n2 + " ");
		for(int i=3; i<=10; i++)
		{
			 n3=n1+n2;
			System.out.print(n3 + " ");   //0   //1   //1	
			
	        n1=n2;          //1   //2
	        n2=n3;        //1   //2
		}                 
		}

	}
//0 1 1 2 3 5 8 13 24 

      