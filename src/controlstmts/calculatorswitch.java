package controlstmts;

public class calculatorswitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=30, b=35;
		char op = '+';
	switch(op) {
	
	case '+': System.out.println("Add =" +(a+b));
	break;
	case '-': System.out.println("Sub =" +(a-b));
	break;
	case '*': System.out.println("Mult =" +(a*b));
	break;
	case '/':  if(b==0)

	{
		System.out.println("not divisible by 0");
	}
	else
	{
		System.out.println("Div =" +(a/b));
		break;
	}
	default : System.out.println("Invalid Operations");
	}
	}

}