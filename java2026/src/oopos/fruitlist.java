package oopos;
import java.util.ArrayList;


public class fruitlist {

	public static void main(String[] args) {
		ArrayList<String> fruits = new ArrayList<>();
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Mango");
		fruits.add("Orange");
		fruits.add("Grapes");
		
		System.out.println("Fruits List:" + fruits);
		if (fruits.contains("Apple")) {
			System.out.println("Apple is present in the ArrayList.");
		} else {
			System.out.println("Apple is not present in the ArrayList.");
		}

	}

}
