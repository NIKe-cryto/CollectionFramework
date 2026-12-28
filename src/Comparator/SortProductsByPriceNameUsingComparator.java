package Comparator;
import java.util.*;

public class SortProductsByPriceNameUsingComparator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        IO.readln("Enter Nummber Of Product: ");
        int noofProduct = sc.nextInt();
        

        ArrayList<Product> ar = new ArrayList<>();

        for (int i = 0; i < noofProduct; i++) {
        	IO.readln("Enter Nummber Of Product name: ");
            String productName = sc.next();
            
            IO.readln("Enter Price: ");
            int price = sc.nextInt();
            Product p = new Product(productName, price);

            ar.add(p);
        }

        Comparator<Product> com = new Comparator<Product>() {

            @Override
            public int compare(Product p1, Product p2) {

                int result = Integer.compare(
                    p1.getPrice(), p2.getPrice()
                );

                if (result == 0) {
                    return p1.getProductName()
                             .compareTo(p2.getProductName());
                }

                return result;
            }
        };

        Collections.sort(ar, com);

        for (Product p : ar) {
            p.display();
        }

        sc.close();
    }
}

class Product {

    String productName;
    int price;

    public Product(String productName, int price) {
        this.productName = productName;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public int getPrice() {
        return price;
    }

    public void display() {
        System.out.println(
            "Product Name: " + productName +
            ", Price: " + price
        );
    }
}
