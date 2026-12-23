package Blc;

public class Book {
private String title;
private String author;
private Long isbn;
private Double price;
private Integer quantity;

public Book(String title, String author, long isbn, double price, int quantity) {
	super();
	this.title = title;
	this.author = author;
	this.isbn = isbn;
	this.price = price;
	this.quantity = quantity;
}

public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title = title;
}
public String getAuthor() {
	return author;
}
public void setAuthor(String author) {
	this.author = author;
}
public long getIsbn() {
	return isbn;
}
public void setIsbn(long isbn) {
	this.isbn = isbn;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}


public String displayBook() {
	return "Book [title=" + title + ", author=" + author + ", isbn=" + isbn + ", price=" + price + ", quantity="
			+ quantity + "]";
}



}
