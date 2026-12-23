package Elc;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Vector;

public class removeItem {

	public static void main(String[] args) {


        String element = IO.readln().trim();

        List<String> list = new Vector<>();

        list.add("Movie1");
        list.add("Movie2");
        list.add("Movie3");

        try {
            if (!list.remove(element)) {
                throw new NoSuchElementException();
            }

            IO.println("Updated favorites: " + list);

        } catch (NoSuchElementException e) {
            IO.println("Item not found");
        }
    }



	}


