package programs;


import java.util.Date;
import java.util.Scanner;

public class Demo_Scanner {

	public static void main(String[] args) {
		
		Scanner SC = new Scanner(System.in);
		System.out.println(SC.getClass().getName());
		
		System.out.println("Enter your name:");
		
        String name= SC.nextLine();
        System.out.println("Name :"+name);
        
       System.out.println("Enter your age:"); 
       int age= SC.nextInt();
       System.out.println("Age:"+age);
      
       int a= SC.nextInt();
       int b= SC.nextInt();
       int c= a +b;
       
       System.out.println("Addition of a+b :"+c);
       
       //Date Class
       Date Dt = new Date();
       System.out.println(Dt.toString());
       
       //Math Class
      
       int d= 10;
       int e=20;
       System.out.println("Max value:"+Math.max(d, e));
       System.out.println("Min value:"+Math.min(d, e));
    	   
       }
       
	}


