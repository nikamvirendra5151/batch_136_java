package programs;

public class All_Operators {

	public static void main(String[] args) {
	
		// Arithmetic Operators
		int a= 20 ; int b= 10;
		
		System.out.println("This is begining ");
		System.out.println("Arithmetic Operators:");
		
		System.out.println("a+b :"+(a+b));
		System.out.println("a-b :"+(a-b));
		System.out.println("a/b :"+(a/b));
		System.out.println("a*b :"+(a*b));
		System.out.println("a%b :"+(a%b));
		
		// Comparsion Operators
		
		System.out.println(" Comparsion Operators:");
		System.out.println("a == b :"+(a == b));
		System.out.println("a != b :"+(a != b));
		System.out.println("a > b  :"+(a >b));
		System.out.println("a >= b :"+(a >= b));
		System.out.println("a < b  :"+(a < b));
		System.out.println("a <= b :"+(a <= b));
		
		// Logical Operator
		
		System.out.println(" Logical Operators:");
		boolean x= true, y= false;
		System.out.println("x && y :"+(x && y));
		System.out.println("x || y :"+(x || y));
		System.out.println("!x     :"+(!x ));
		
		// Assignment Operator
		
		System.out.println(" Assignment Operator :");
		int c= 10;
		System.out.println("this value of c :"+c);
	    c+=5;
		System.out.println("this new value of c :"+c);
		c-=3;
		System.out.println("this one more new value of c :"+c);
		c*=2;
		System.out.println("this one more new value of c :"+c);
		c/=2;
		System.out.println("this one more new value of c :"+c);
		c%=2;
		System.out.println("this modulo of c :"+c);
		
		//Unary operator
		
		System.out.println(" Unary Operator :");
		int d=5;
		System.out.println("++d :"+(++d)); // Pre Increment
		System.out.println("d++ :"+(d++)); // Post Increment
		System.out.println("this is internal value of d:"+d);
		
		System.out.println("--d :"+(--d)); // Pre Decrement
		System.out.println("d-- :"+(d--)); // Post Decrement
		System.out.println("this is internal value of d:"+d);
		
		
		}
}
