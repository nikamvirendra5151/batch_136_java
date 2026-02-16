package programs;

public class Demo_Arrey2 {

	public static void main(String[] args) {
		
		int[] age = {10,20,30,40,50,60,70,80};
		
		//System.out.println(age[0]);
		
		//for (int i=0; i<age.length; i++) {
			//System.out.println(age[i]);
		//}
		 for(int i=age.length-1; i>=0; i--) {
			System.out.println(age[i]); 
		 }
	}

}
