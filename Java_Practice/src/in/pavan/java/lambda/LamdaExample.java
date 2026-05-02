package in.pavan.java.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class LamdaExample {
	
	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1,4,5,3,6,22,56,12);
		
		//list.forEach(n -> System.out.println(n));
		
		Consumer<Integer> method = (n)-> System.out.println(n);
		
		list.forEach(method);
		
	}

}
