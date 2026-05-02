package oops;

class Shape
{
	public void Area()
	{
		System.out.println("Calculating the Area");
	}
}

class Rectangle extends Shape
{
	int length;
	int breadth;
	
	Rectangle(int l, int b)
	{length =l;
	breadth =b;
	}
	
	@Override
	public void Area()
	{
		int res= length*breadth;
		System.out.println("Area of Rectangle:" + res);		
	}
}

class Circle extends Shape
{
	double Radius;
	
	Circle (double r)
	{
		Radius=r;
	}
	@Override
    public void Area() {
        double res = 3.14 * Radius * Radius;
        System.out.println("Area of Circle: " + res);
    }

}
public class HierarchialInheritancePracQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Shape s; 

        s = new Rectangle(5, 4); 
        s.Area(); 

        s = new Circle(3);  
        s.Area(); 
	}

}
