package programs;

public class Demo_Method {

	public static void main(String[] args) {
		System.out.println("This is Method");

		Calcultator C1 = new Calcultator();
		int d = C1.add(10, 20);
		System.out.println(d);
	}
}
class Calcultator{
	int add(int a,int b) {
		return a + b;
	}
}