package in.pavan.java.stream;


public class Employee {
	
	public Integer empId;

	public String empName;

	public Integer age;
	public String active;
	public String department;
	public Integer yearOfJoining;
	public Long empSalary;

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", age="
				+ age + ", active=" + active + ", department=" + department
				+ ", yearOfJoining=" + yearOfJoining + ", empSalary="
				+ empSalary + "]";
	}

	public Employee() {

	}

	public Employee(Integer empId, String empName, Integer age, String active,
			String department, Integer yearOfJoining, Long empSalary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.age = age;
		this.active = active;
		this.department = department;
		this.yearOfJoining = yearOfJoining;
		this.empSalary = empSalary;
	}

	public Integer getEmpId() {
		return empId;
	}

	public void setEmpId(Integer empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public Integer getYearOfJoining() {
		return yearOfJoining;
	}

	public void setYearOfJoining(Integer yearOfJoining) {
		this.yearOfJoining = yearOfJoining;
	}

	public Long getEmpSalary() {
		return empSalary;
	}

	public void setEmpSalary(Long empSalary) {
		this.empSalary = empSalary;
	}

	
	


}
