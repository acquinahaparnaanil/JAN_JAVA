package pkg;

public class swapvariable {

	public static void main(String[] args) {
		int a=20, b=10, temp;
		temp=a; //20
		a=b; //10
		b=temp; //20
		System.out.println("After swapping");
		System.out.println("a=" +a);
		System.out.println("b=" +b);
	}

}
