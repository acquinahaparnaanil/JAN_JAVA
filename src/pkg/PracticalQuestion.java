package pkg;

public class PracticalQuestion {
	public static void main(String[] args) {
		
		System.out.println("---Relational Operations---");
		int a=23, b=45;
		System.out.println(a==b);
		
		System.out.println("---Ternary Operations---");	
	//variable=condition?exp1:exp2;
		int c=55,d=70;
		String value=c>50 && c<d? "c>50 is true":"c<d is true";
		System.out.println(value);
		
		System.out.println("---Arithmetic Operations---");
		int e=17;
		//to get second digit from left for a 2 digit number
		int seconddigit =e%10; //17%10=7
		System.out.println("seconddigit:"+seconddigit);
		
		
		
	}

}
