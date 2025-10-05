package basic.java;
import java.util.*; // using scanner it runs in console 
public class AdditionScanner {
	
	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		System.out.println("Enter the number");
		int a =s.nextInt();
		int b =s.nextInt();
		int c = a+b;
		System.out.println("AdditionScanner a = "+a+" and b = "+b+" is " +c);
	}
}