package practices;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.security.auth.x500.X500Principal;

public class StringPractice {
	
	public static void main(String[] args) {
		
		//List<Integer> list11 = Arrays.asList(1,2,3,4,5,6,7,9);

		//System.out.println(list11);
		
		Integer a[] = {1,2,3};
		Integer b[] = {1,2,3,4,5,6};
	
		
		List<Integer> list = new ArrayList<>();
		List<Integer> asList = Arrays.asList(a);
		list.addAll(asList); //a
		
		list.addAll(Arrays.asList(b));//b
		
		System.out.println(list);
		
		Set<Integer> duplicates = list.stream().collect(Collectors.toSet());
		System.out.println(duplicates);
		
		List<Integer> collect = list.stream().distinct().collect(Collectors.toList());
		System.out.println(collect);
		
		List<List<Integer>> al = Arrays.asList(Arrays.asList(1,3,5), Arrays.asList(5,6,8,9));
		List<Integer> collect2 = al.stream().flatMap(lis -> lis.stream().map(z -> z * 2)).collect(Collectors.toList());
		System.out.println(collect2);
		
		List<Integer> collect3 = al.stream().flatMap(List::stream).map(z -> z *2).collect(Collectors.toList());
		System.out.println(collect3);
		
		
	}

}
