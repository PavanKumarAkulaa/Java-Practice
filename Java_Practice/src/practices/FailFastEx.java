package practices;

import java.util.ArrayList;
import java.util.Iterator;

public class FailFastEx {
	
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();
		list.add("Pavan");
		list.add("Kumar");
		list.add("Raju");
		
		Iterator<String> iterator = list.iterator();
		
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
			
			list.add("Varun");
			
		}
	}

}
