package practices;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailSafeEx {
	
	public static void main(String[] args) {
		CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();
		list.add(22);
		list.add(44);
		list.add(12);
		
		Iterator<Integer> itr = list.iterator();
		
		while (itr.hasNext()) {
			Integer i = itr.next();
			System.out.println(i);
			
			if(i==44) {
				list.add(56);//this will not printed , This means it has created a separate copy of the collection
			}
		}
		
		System.out.println("======================");
		list.forEach((i) -> System.out.println(i));
	}

}
