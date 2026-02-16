package programs;

public class Demo_Fibonacci {

	public static void main(String[] args) {
	
		int a= 0;
		int b= 1;
		int c= 10;
		
		System.out.println(a+""+b+""+c);
		
		for(int i=2 ;i<=c; i++) {
			
			int d= a+b;
			System.out.println(" "+d);
			a=b;
			b=d;
		}

	}

}
