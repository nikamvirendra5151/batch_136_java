package programs;

public class Demo_Constructor_Param {

	public static void main(String[] args) {
		
		System.out.println(" This is Begining");

		Emp e1 = new Emp(101,"Virendra");
		Emp e2 = new Emp(102,"Ajay");
	}
}
class Emp{
	 Emp(int id,String name){
		 
		 System.out.println("This is Parameterzied Constructor");
		 System.out.println(id+" "+name);
	 }
}