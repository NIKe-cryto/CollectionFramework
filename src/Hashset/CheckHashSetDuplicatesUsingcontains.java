package Hashset;

import java.util.*;
public class CheckHashSetDuplicatesUsingcontains {

	    public static void main(String[] args) {
	       
	       HashSet<Integer> hs=new HashSet<>();

	       ProductCodes ps=new ProductCodes(hs);
	       int noofProduct=Integer.parseInt(IO.readln());
	    if(noofProduct<=0){
	        IO.println("Invalid number of product codes");
	        return;
	      }

	       for(int i=0;i<noofProduct;i++)
	       {
	        int codes=Integer.parseInt(IO.readln());
	        boolean result=ps.addCode(codes);
	        IO.println("Code "+codes+" added: "+result);
	       }
	       
	        
	    }
	}
	class ProductCodes{
	    Set<Integer> codes;

	  public ProductCodes(Set<Integer> codes)
	{
	    this.codes=codes;
	}

	public boolean addCode(int code)
	{
	    if(codes.contains(code))
	    {
	        return false;
	    }
	    else
	    {
	        codes.add(code);
	        return true;
	    }
	}

	}
	

