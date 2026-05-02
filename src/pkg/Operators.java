package pkg;

public class Operators {

	public static void main(String[] args) {
		System.out.println("---Arithmetic Operations---");
		
		int a=20,b=10;
		System.out.println("a+b="+(a+b));
		System.out.println("a-b="+(a-b));
		System.out.println("a*b="+(a*b));
		System.out.println("a/b="+(a/b)); //quotient
		System.out.println("a%b="+(a%b)); //reminder
		
		System.out.println("---Assignement Operations---");
		System.out.println(a+=b);//a=a+b=30
		System.out.println(a-=b);//a=a-b=20
		
		System.out.println("---Relational Operations---");
		int n1=20, n2=30;
		System.out.println(n1==n2);
		System.out.println(n1<n2);
		System.out.println(n1>n2);
		System.out.println(n1>=n2);
		System.out.println(n1<=n2);
		System.out.println(n1!=n2);
		
		System.out.println("---Logical Operations---");
		// A   B   A&&B   A||B   !A   !B
		// T   T    T       T     F    F 
		// T   F    F       T     F    T
		// F   T    F       T     T    F
		// F   F    F       F     T    T
		
		String un="abc";
		String pswd="abc123";
		
		System.out.println(un=="abc" && pswd=="abc123");
		System.out.println(un=="abc" || pswd=="abc");
		System.out.println(!(un=="abc"));
		
		System.out.println("---Unary Operations---");
		//++,--
		//++  post increment, pre-increment
		int v1=6;
		System.out.println(v1++); //6
		System.out.println(v1); //7
		System.out.println(++v1); //8
		
		System.out.println("---Ternary Operations---");
		//variablename=condition? exp1:exp2
		int v2=20, v3=10;
		String value=v2>v3? "v2 is greater":"v3 is greater";
		System.out.println(value);
		
	}
}
