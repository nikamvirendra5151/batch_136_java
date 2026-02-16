package programs;

public class Demo_Switch {

	public static void main(String[] args) {
		System.out.println(" This is begining");
		
		int num=6;
		switch(num) {
		case 1:
			System.out.println("Hello Pune");
			break;
			
		case 2:
			System.out.println("Hello mumbai");
			break;
		
		case 3:
			System.out.println("Hello Banglore");
			break;
			
		case 4:
			System.out.println("Hello Channai");
			break;
			
		case 5:
			System.out.println("Hello Nashik");
			break;
			
			default:
				System.out.println("Hello Virendra");
		}
		String fruit="apple";
		switch(fruit) {
		case "apple":
			System.out.println("This is apple");
			break;
			
		case "Banana":
			System.out.println("This is Banana");
			break;
			
		default:
			System.out.println("This is not fruit");
			
		}
				

	}

}
