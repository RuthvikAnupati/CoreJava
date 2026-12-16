package collections;

import java.util.ArrayList;
import java.util.Collection;

public class ArrayListDemo1 {

	public static void main(String[] args) {
		Collection<Integer> c1 = new ArrayList<>();
		
		c1.add(10);
		c1.add(45);
		c1.add(233);
		
		System.out.println(c1);
	}

}
