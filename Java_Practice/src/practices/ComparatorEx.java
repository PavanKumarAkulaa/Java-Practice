package practices;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Students{

	int rollNo;
	String name;
	int age;
	
	
	
	public Students(int rollNo, String name, int age) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.age = age;
	}
}

class AgeComparator implements Comparator<Students>{

	@Override
	public int compare(Students o1, Students o2) {
		if (o1.age == o2.age) {
			return 0;
		}
		else if (o1.age > o2.age) {
			return 1;
		}
		else {
			return -1;
		}
		
	}	
}

class NameComparator implements Comparator<Students>{

	@Override
	public int compare(Students o1, Students o2) {
		return o1.name.compareToIgnoreCase(o2.name);
	}
	
}

public class ComparatorEx {
	public static void main(String[] args) {
		ArrayList<Students> students = new ArrayList<>();
		students.add(new Students(1, "Pavan", 21));
		students.add(new Students(2, "Raju", 44));
		students.add(new Students(3, "Kiran", 11));
		students.add(new Students(4, "Varun", 76));
		
		Collections.sort(students, new AgeComparator());//sorting by age
		students.forEach((st) -> System.out.println(st.rollNo+" "+st.name+" "+st.age));
		
		
		Collections.sort(students, new NameComparator());// sorting by name
		students.forEach((st) -> System.out.println(st.rollNo+" "+st.name+" "+st.age));
	}

}
