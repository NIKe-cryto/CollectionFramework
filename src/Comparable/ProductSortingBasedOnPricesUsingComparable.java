
package Comparable;

import java.util.*;

class Product implements Comparable<Product> {

    String productname;
    int price;

    public Product(String productname, int price) {
        this.productname = productname;
        this.price = price;
    }

    @Override
    public int compareTo(Product pro) {
        return Integer.compare(this.price, pro.price);
    }

    public void display() {
        IO.println("Product Name: " + productname + ", Price: " + price);
    }
}

public class ProductSortingBasedOnPricesUsingComparable {

    public static void main(String[] args) {

        int noofproduct = Integer.parseInt(IO.readln().trim());

        ArrayList<Product> p = new ArrayList<>();

        for (int i = 0; i < noofproduct; i++) {

            String productname = IO.readln();
            int price = Integer.parseInt(IO.readln().trim());

            Product pr = new Product(productname, price);

            p.add(pr);
        }

        // Sort products based on price
        Collections.sort(p);

        // Display sorted products
        for (Product pi : p) {
            pi.display();
        }
    }
}
