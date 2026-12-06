package week1;
import java.util.Scanner;

public class Q7 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the principal");
		double principal = input.nextDouble();
		
		System.out.println("Enter the rate");
		double rate = input.nextDouble();
		
		System.out.println("Enter the year");
		double year = input.nextDouble();
		
		double interest = principal*rate*year;
		
		System.out.println("The interset amount is"+interest);
		
		
		
		
		
		
		
	}

}
