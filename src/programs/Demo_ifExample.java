package programs;

public class Demo_ifExample {

	public static void main(String[] args) {
		
		String actual="ABCD";
		String expected= "ABcd";
				if (actual.equals(expected)) {
					System.out.println("Test case is pass");	
			}  else {
	 System.out.println("Test case is fail");
 }
	
				if (actual.equalsIgnoreCase(expected)) {
					System.out.println(" Test result is pass");
				} else {
					System.out.println("Test result is fail");
				}
	}
}
	


