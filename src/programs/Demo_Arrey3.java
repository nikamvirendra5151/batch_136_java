package programs;

public class Demo_Arrey3 {

	public static void main(String[] args) {
		
		int[] a = {5,10,20,30,40,50};
		
		int sum = 0;
		int max = a[0];
		int min = a[0];
		
		for(int i=0 ; i<a.length; i++) {
		 sum = sum + a[i];
		 
		 if(a[i]>max) {
			 max=a[i];
			 
			 if(a[i]<min) {
				 min=a[i];
			 }
		 }
		}
       System.out.println("This is sum of arrey : "+sum);
       System.out.println("This is max element of arrey : "+max);
       System.out.println("This is min element of arrey : "+min);
	}

}
