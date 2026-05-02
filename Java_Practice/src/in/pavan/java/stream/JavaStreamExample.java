package in.pavan.java.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import array.increaseASize;

public class JavaStreamExample {  
    public static void main(String[] args) {  
        List<Product> productsList = new ArrayList<Product>();  
        //Adding Products  
        productsList.add(new Product(1,"HP Laptop",25000f));  
        productsList.add(new Product(2,"Dell Laptop",30000f));  
        productsList.add(new Product(3,"Lenevo Laptop",28000f));  
        productsList.add(new Product(4,"Sony Laptop",28000f));  
        productsList.add(new Product(5,"Apple Laptop",30000f));
        productsList.add(new Product(5,"Apple Laptop",30000f));
        productsList.add(new Product(6,"Apple Laptop",30000f));
        productsList.sort(Comparator.comparing(Product::getName).thenComparing(Product::getPrice).thenComparing(Product::getId));
		
		  for(Product p : productsList) {
		  System.out.println(p.getId() + " " + p.getName() + " "+p.getPrice());
		  }
		 
		  System.out.println("=========");
        
        productsList.stream().sorted(Comparator.comparing(Product::getName)).forEach(p -> System.out.println(p.getId() + " " + p.getName() + " "+ p.getPrice()));
        
        //System.out.println(productsList);
        //Stream<List<Product>> of = Stream.of(productsList);
        
        System.out.println("-----");
        List<String> productPriceList = productsList.stream()
        											.filter(p -> p.price < 100000)
        											.map(p -> p.name)
        											.collect(Collectors.toList());
        System.out.println(productPriceList);
        
        List<String> namesList = productsList.stream()
        									 .filter(p -> p.name == "HP Laptop")
        									 .map(p -> p.name)
        									 .collect(Collectors.toList());
        System.out.println(namesList);
        
        productsList.stream()
        			.filter(p -> p.price == 30000)
        			.forEach(product -> System.out.println(product.name));
        
        System.out.println("=====");
        productsList.stream()
		.filter(p -> p.price == 30000)
		.forEach(System.out::println);
        
        Float totalPrice = productsList.stream()  
                .map(product->product.price)  
                .reduce(0.0f,(sum, price)->sum+price);   // accumulating price  
        System.out.println(totalPrice);  
        System.out.println("aaaaaaaaaaaaaaaaaaa");
        //peek()
    
    	 List<Float> collecttt = productsList.stream()
    	.filter(p -> p.price > 1000)
    	.peek(i -> System.out.println("Before Map :" + i.price))
    	.map(p -> p.price*2)
    	.peek(System.out::println)
    	.collect(Collectors.toList());
        
    	 System.out.println(collecttt);
    	 
    	 System.out.println("--------");
    	 productsList.stream().peek(System.out::println).count();
    	 
    	 System.out.println("--------");
    	 
    	 //Converting list to map
    	 Map<String, List<Product>> collectMap = productsList.stream().collect(Collectors.groupingBy(Product::getName));
    	 
    	 collectMap.forEach((key,value) -> System.out.println("Name :" + key + "Products :" + value));
    	 
    	 //foreach
    	 System.out.println("foreach==========Consumer functional interface====");
    	 Consumer<Product> productConsumer = (pros) -> System.out.println(pros);
    	 productsList.forEach(productConsumer);// foreach method expecting consumer //type1
    	 productsList.forEach((prod) -> System.out.println(prod));// productList is a collection //type2
    	 
    	 System.out.println("Stream==================");
    	 Stream<Product> productStream = productsList.stream();
    	 productStream.forEach(productConsumer);
    	 
    	 System.out.println("======map==== function functional interface=====");
    	 Function<Product, String> productNameFunction = prods -> prods.getName();
    	 productsList.stream().map(productNameFunction).forEach(nam -> System.out.println(nam)); // map method expection function //type1
    	 productsList.stream().map(produ -> produ.name).forEach(nam -> System.out.println(nam));//type2
    	 
    	 
    	 //filter is taking Predicate functional interface as parameter
    	 System.out.println("filter is taking Predicate functional interface");
    	 Predicate<Product> prodsPredicate = preds -> preds.getName().equalsIgnoreCase("Apple Laptop");
    	 productsList.stream().filter(prodsPredicate).forEach(System.out::println);
    	 productsList.stream().filter(prod -> prod.getName().equalsIgnoreCase("Apple Laptop")).forEach(System.out::println);
    	 
    	 List<Integer> li = Arrays.asList(1,3,4,2,6,8,33,22);
    	 Predicate<Integer> pred = p -> p%2 == 0;
    	 li.stream().filter(pred).forEach(System.out::println);
    	 
    	 //parallel stream
    	 System.out.println("====================");
    	 List<Integer> listOfNumbers = Arrays.asList(1, 2, 3, 4);
    	 listOfNumbers.stream().parallel().forEach(s -> System.out.println(s + "Parallel Thread  with parallel method"+ Thread.currentThread().getName()));
    	 listOfNumbers.stream().forEach(s -> System.out.println(s + "Sequential Thread "+ Thread.currentThread().getName()));
    	 System.out.println("===================");
    	 listOfNumbers.parallelStream().forEach(s -> System.out.println(s + "Parallel Thread "+ Thread.currentThread().getName()));
    }  
}  