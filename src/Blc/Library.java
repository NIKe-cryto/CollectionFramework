package Blc;

import java.util.ArrayList;
import java.util.Iterator;

public class Library {

	private ArrayList<Book> books;

	public Library() {
		super();
		books = new ArrayList<>();
	}

	public void addbook(Book book) {
		if(searchBookByISBN(book.getIsbn())!=null)
			
{		
System.out.println("ISBN ..... already exists.");
		} else {
			books.add(book);
			System.out.println("Book added "+book.getIsbn()+" successfully...");

		}
	}

	private Book searchBookByISBN(long isbn) {
		
		for(Book b1:books)
		{
			if(b1.getIsbn()==isbn){
				
				return b1;
			}
			
		}
    
		return null;
		
	}

	public void displayAllBooks() {
		for(Book book:books)
		{
			IO.println(book);
		}

	}

	public void updateBookQuantityByISBN(long isbn, int newQuantity) {
		try {
		if(newQuantity<=0)
		{
			throw new IllegalArgumentException();
		}
		}
		catch(IllegalArgumentException e) {
		for(Book b:books)
		{
			if(b.getIsbn()==isbn)
			{
				b.setQuantity(newQuantity);
				
			}
		}
		}
	}

	public void deleteBookByTitle(String title) {

		if(title.isBlank())
		{
			throw new IllegalArgumentException("Title Can Not be Blank");
		}
		boolean isRemove =false;
		Iterator<Book>itr=books.iterator();
		
		while(itr.hasNext())
		{
			Book book=itr.next();
			if(book.getTitle().equals(title))
			{
				itr.remove();
			}
		}
		if(isRemove)
		{
			IO.println("Book Deleted succesFully!!!");
		}
		else {
			IO.println("Book not Found");
		}
				
	}

}
