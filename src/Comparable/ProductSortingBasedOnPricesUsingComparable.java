package Comparable;

import java.util.*;
public class ProductSortingBasedOnPricesUsingComparable {

	public class Main {
	    public static void main(String[] args) {
	       int noofproduct=Integer.parseInt(IO.readln());        
	         
	         ArrayList<Product> p=new ArrayList<>();
	         for(int i=0; i<noofproduct; i++)
	         {
	            String productname=IO.readln();
	            int price=Integer.parseInt(IO.readln());
	         
	         Product pr=new Product(productname,price);
	           p.add(pr);
	            
	         


	Collections.sort(p);

	  for(Product pi:p)
	  {
	    pi.display();
	  }

	    }
	}
	class Product implements Comparable<Product>{

	    String productname;
	    int price;

	    public Product(String productname,int price)
	    {
	        this.productname=productname;
	        this.price=price;
	    }
	    public int compareTo(Product pro)
	    {
	        return Integer.compare(this.price,pro.price);
	    }

	public void display()
	{
	    IO.println("Product Name: "+productname+", Price: "+price);
	}
	}
}
	}
