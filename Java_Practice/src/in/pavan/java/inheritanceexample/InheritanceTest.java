package in.pavan.java.inheritanceexample;

public class InheritanceTest {
	
	public static void main(String[] args) {
		
		Animal animal = new Animal();
		animal.eat();
		System.out.println(animal.hey());
		//Dog d =(Dog) animal;
		
	
		
		Dog dog  = new Dog();
		dog.eat();
		dog.sleep();
		dog.bark();
		
		///hierancy inheritance //
		Tiger tiger = new Tiger();
		tiger.eat();
		tiger.sleep();
		tiger.walking();
		
		//multi level inheritance
		BabyDog babyDog = new BabyDog();
		babyDog.bark();
		babyDog.eat();
		babyDog.sleep();
		babyDog.babySayHello();
		
		Animal animal2 =(Animal) new Dog(); //upcasting
		animal2.eat();
		Dog dog2 = (Dog) animal2;//downcasting
		dog2.bark();
	}

}
