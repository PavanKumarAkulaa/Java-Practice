package methodref;

import java.util.Arrays;
import java.util.Collections;

interface Sayable{
	
	void say(String ab);
	
}

public class MethodRefEx {
	
	{
		System.out.println("instance method for testing");
	}
	
	public MethodRefEx(String msg) {
		System.out.println(msg+"constructor calling");
	}
	
	public static void saySomething(String s) {
		System.out.println("calling static method");
	}
	
	public void helloSomething(String s) {
		System.out.println("Instance method calling");
	}
	
	public static void main(String[] args) {
		
		Sayable sayable1 = (a) -> MethodRefEx.saySomething(a);// lambda expressions
		sayable1.say("Pavan");
		
		Sayable sayable  = MethodRefEx::saySomething;// static method reference
		sayable.say("Kumar");
	
		
		//instance method
		
		MethodRefEx methodRefEx = new MethodRefEx("hey ");//creating object
		
		Sayable s1 = (a) -> methodRefEx.helloSomething(a);// lambda expression
		s1.say("test");
		
		
		Sayable s2 = methodRefEx::helloSomething;// instance method reference
		s2.say("test");
		
		//construtor
		
		Sayable sayable22 = (a) -> new MethodRefEx(a);// lambda expressions
		
		
		Sayable sayable44  = MethodRefEx::new;// static method reference
		
		
		//Reference to an instance method of an arbitrary object of a particular type
		
		String[] stringArray = {"pavan","Kumar","RajU","VaRun","kalYan"};
		
		
		Arrays.sort(stringArray, String::compareToIgnoreCase);// method reference
		
		for(String a: stringArray) {
			System.out.println(a);
		}
		
		
		
		
		
		
		
	}

}
