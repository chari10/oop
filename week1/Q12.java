package week1;


class Rectangle{
	double width = 25;
	double height= 12;
	
	Rectangle(double width , double height){
		this.width = width;
		this.height = height;
	}
 		

@Override
public String toString() {
	
	return "width:"+width+ "   " +"height"+height;
	
	
}}


public class Q12 {
	public static void main(String[] args) {
		Rectangle  total = new Rectangle(25,12);
		
		
		
		System.out.println("the total is "+total);
		
		
		
	}

}
