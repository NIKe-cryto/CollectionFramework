package Elc;

import Blc.Book;
import Blc.Library;

public class LibrarySystemMain {

	public static void main(String[] args) {
         while(true) {
		System.out.println("1.Add book");
		System.out.println("2.Display book");

		System.out.println("3.Update book");

		System.out.println("4.Delete book");
		

        int choice=Integer.parseInt(IO.readln("Enter your choice"));
       
        switch(choice)
        {
        case 1->{
        	String title=IO.readln();
        	String author=IO.readln();
        	long isbn=Long.parseLong(IO.readln());
        	Double price=Double.parseDouble(IO.readln());
        	Integer quantity=Integer.parseInt(IO.readln());
        	
        	Library lb=new Library();
        	lb.addbook(new Book(title,author,isbn,price,quantity));
        	
        }
        case 2->{
        	String title=IO.readln();
        	String author=IO.readln();
        	long isbn=Long.parseLong(IO.readln());
        	Double price=Double.parseDouble(IO.readln());
        	Integer quantity=Integer.parseInt(IO.readln());
        	
        	Library lb=new Library();
        	lb.displayAllBooks();
        	
        }
        case 3->{
        	String title=IO.readln();
        	String author=IO.readln();
        	long isbn=Long.parseLong(IO.readln());
        	Double price=Double.parseDouble(IO.readln());
        	Integer quantity=Integer.parseInt(IO.readln());
        	
        	Library lb=new Library();
        	lb.updateBookQuantityByISBN(isbn, choice);
        	
        }
        case 4->{
        	String title=IO.readln();
        	String author=IO.readln();
        	long isbn=Long.parseLong(IO.readln());
        	Double price=Double.parseDouble(IO.readln());
        	Integer quantity=Integer.parseInt(IO.readln());
        	
        	Library lb=new Library();
        	lb.deleteBookByTitle(title);
        	
        }
        }
		
         }
         
         

	}

}
