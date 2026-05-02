package association;

import java.util.List;

class School{
	
	public String schoolName;
	public Students students;
	
	public School(String schoolName) {
		
		this.schoolName = schoolName;
		
	}
	
	public String getSchoolName() {
		return schoolName;
	}

	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}

	public Students getStudents() {
		return students;
	}

	public void setStudents(Students students) {
		this.students = students;
	}

	public void addStudents() {
		System.out.println("School Name :" + schoolName);
		System.out.println("Student Id: " + students.studentId +" "+"Student Name : "+students.name);
	}
	
	
	
	
	
}

class Students{
	public String name;
	public String studentId;
	
	public Students(String name, String studentId) {
		
		this.name = name;
		this.studentId = studentId;
	}

}


public class AggregationExample {
	public static void main(String[] args) {
		Students s1 = new Students("Pavan", "1");
		Students s2 = new Students("kumar", "2");
		
		School sc1 = new School("ABC");
		sc1.setStudents(s2);
		sc1.addStudents();
	}

}
