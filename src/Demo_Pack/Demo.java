package Demo_Pack;



public class Demo {

	public static void main(String[] args) {
		
		System.out.println("This is begining");

		Two t2 = new Two();
		t2.banglore();
		
        Three t3 = new Three ();
        t3.mumbai();
        
        Four f4 = new Four ();
        f4.Pune();
        
		
	}

}
class Two{
	public void  banglore (){
		System.out.println("This is banglore");{
			
		}
		
	}
	
}
class Three{
	public void mumbai () {
		System.out.println(" This is mumbai");{
			
		}
	}
}
class Four{
	public void Pune(){
		System.out.println(" This is Pune");
		
	}
}