package programs;

public class Instance_Variable {

	int a= 20;
	int b= 10;
	
	int c= a+b;
	
	public static void main(String[] args) {
		
		Instance_Variable IV = new Instance_Variable();
		
		System.out.println("This is Instance variable addition :"+IV.c);
	}

}
