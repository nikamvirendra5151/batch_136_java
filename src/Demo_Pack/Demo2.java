package Demo_Pack;

import Demo_Pack2.Demo4;

public class Demo2 {

	public static void main(String[] args) {
		System.out.println(" this is begining");
		
		Five f5 = new Five();
		f5.Dhule();
		f5.Sakri();
		f5.Nagpur();
		f5.Gujarat();
		
		Demo3 D3 = new Demo3();
		D3.GOA();
		D3.Delhi();
		
		Demo4 D4 = new Demo4();
		D4.USA();
	}

}
class Five {
 public void Dhule() {
	 System.out.println("This is Dhule");
	 
 }
 public void Sakri() {
	 System.out.println(" This is sakri");
	 
 }
 public void Nagpur() {
	 System.out.println("This is Nagpur");
 }
 public void Gujarat() {
	 System.out.println("This is Gujarat");
 }
 }

