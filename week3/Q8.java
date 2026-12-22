package week1;
import java.util.Scanner;

public class Q8 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("first enter the number");
	
		double input1 = sc.nextDouble();
		System.out.println("enter the second number");
		double input2 = sc.nextDouble();
		
		double add = input1 + input2;
		double sub = input1 - input2;
		double mul = input1 * input2;
		double div = input1 / input2;
		
	
		System.out.println("addition:"+add);
		System.out.println("sub:" +sub);
		System.out.println("mul:" +mul);
		System.out.println("div:"  +div);
		
		
		
	}

}
