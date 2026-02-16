package programs;

public class Demo_Arrey {

	public static void main(String[] args) {
		System.out.println("This is Arrey");

		int[] a = new int[10];
		System.out.println(a.getClass().getName());
		
		int [][] b = new int[10][10];
		System.out.println(b.getClass().getName());
		
		String [] str = new String[20];
		System.out.println(str.getClass().getName());
		
		float [] f = new float [10];
		System.out.println(f.getClass().getName());
	}

}
