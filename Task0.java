package CollectionFramework.List;

import java.util.ArrayList;
public class Task0 {
	public static void main(String[] args) {
		int c=0;
		ArrayList<Book> a=new ArrayList<Book>();
		
		Book b1=new Book(1,"java",100.0,4.0F,"programming");
		Book b2=new Book(2,"chhava",500.0,4.5F,"biography");
		Book b3=new Book(3,"wings of fire",400.0,4.2F,"Fiction");
		Book b4=new Book(4,"panipat",700.0,4.3F,"history");
		Book b5=new Book(5,"biology",300.0,4.0F,"science");
		Book b6=new Book(6,"math",800.0,4.0F,"science");
		Book b7=new Book(7,"data structure",350.0,3.0F,"programming");
		Book b8=new Book(8,"marathi",500.0,4.1F,"language");
		Book b9=new Book(9,"python",700.0,2.0F,"programming");
		Book b10=new Book(10,"english",900.0,4.8F,"Fiction");
		
		a.add(b1); a.add(b2); a.add(b3); a.add(b4); a.add(b5); 
		a.add(b6); a.add(b7); a.add(b8); a.add(b9); a.add(b10);
		
		  System.out.println("Display titles of all books from the Fiction genres:");
	        for (Book b : a) {
	            if (b.genre.equalsIgnoreCase("Fiction")) {
	                System.out.println(b.title);
	            }
	        }
	        
	        System.out.println("Display price of all Science books :");
	        for (Book b : a) {
	            if (b.genre.equalsIgnoreCase("science")) {
	                System.out.println(b.price);
	            }
	        }
	        
	        System.out.println("Count number of books which are from the History genre:");
	        for (Book b : a) {
	            if (b.genre.equalsIgnoreCase("history")) {
	            	c++;
	                System.out.println(b.title);
	            }
	        }
	        System.out.println(c);
	        
	        System.out.println("Display only those books whose rating is above 4.0 :");
	        for (Book b : a) {
	            if (b.rating>4.0) {
	                System.out.println(b.rating);
	            }
	        }
	        
	        System.out.println("\nAll book information:");
	        for (Book b : a) {
	          b.display();
	          System.out.println("");
	        }
	}

}
