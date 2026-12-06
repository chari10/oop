package week1;

class Book{
	String title = "The love story";
	String author = "hanish";
	int year = 2020;
	
@Override
public String toString() {
	return title+" "+author+" "+year;
	
   } 
   }

public class Q11{
	public static void main(String[] args) {
		
		Book b1 =new Book();
		System.out.println(b1);
		
	}
}

	
