import java.util.*;
public class FruitListmanagement {
	    public static void main(String[] args) {
	        int size=Integer.parseInt(IO.readln("Enter Size: ").trim());
	      
	      
	        String[] str=new String[size];
	         for(int i=0;i<str.length;i++)
	         {
	            str[i]=IO.readln("Enter Fruit: ");
	         }
	        ArrayList<String> list=new ArrayList(Arrays.asList(str));
	       int index=Integer.parseInt(IO.readln("Enter Index: "));
	       String nfruit=IO.readln("Enter new Fruit: ");
	       FruitList f=new FruitList(list);
	       f.updateFruit(index,nfruit);
	       f.displayFruit();

	        
	    }
	}
	class FruitList{
	    List<String>fruit;
	    public FruitList(List<String>fruit)
	    {
	        this.fruit=fruit;
	    }
	    public void updateFruit(int index,String nfruit)
	    {
	        if(fruit.size()>index)
	        {

	        
	        fruit.set(index,nfruit);
	        }
	        else{
	        IO.println("Invalid index");
	        System.exit(0);
	        }
	    }
	    public void displayFruit()
	    {
	        
	            IO.println("Fruits: "+fruit);
	            IO.println("Cannot add to fixed-size list");
	      
	    }
	}

