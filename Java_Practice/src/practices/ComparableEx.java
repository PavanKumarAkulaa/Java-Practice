package practices;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class Student implements Comparable<Student>{

	int rollNo;
	String name;
	int age;
	
	
	
	public Student(int rollNo, String name, int age) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.age = age;
	}

	@Override
	public int compareTo(Student oe) {
		if(age == oe.age) {
			return 0;
		}
		else if (age > oe.age) {
			return 1;
		}
		else {
			return -1;
		}
	}
	
}
public class ComparableEx{
	public static void main(String[] args) {
		
		ArrayList<Student> students = new ArrayList<>();
		students.add(new Student(1, "Pavan", 21));
		students.add(new Student(2, "Raju", 44));
		students.add(new Student(3, "Kiran", 11));
		students.add(new Student(4, "Varun", 76));
		
		Collections.sort(students);
		
		students.forEach((a) -> System.out.println(a.rollNo+" "+a.name+" "+a.age));
		
		/*
		 * for(Student s: students) {
		 * System.out.println(s.rollNo+" "+s.name+" "+s.age);
		 * }
		 */
		
		
	}
}
