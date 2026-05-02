package in.pavan.java.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import javax.swing.SortingFocusTraversalPolicy;

public class EmployeeStreams {

	public static void main(String[] args) {
		List<Employee> employeeList = new ArrayList<>();

		createEmployeeList(employeeList);
		
		List<Integer> list =Arrays.asList(1,3,4,2,55,33,22,15);
		Optional<Integer> int1 = list.stream().collect(Collectors.maxBy(Comparator.comparing(Integer::intValue)));
		System.out.println(int1);
		Optional<Integer> nd_max = list.stream().sorted(Collections.reverseOrder()).skip(1).findFirst();
		System.out.println(nd_max);
		Optional<Integer> findFirst = list.stream().sorted().findFirst();
		System.out.println(findFirst);

		
		Optional<Employee> maxSalary = employeeList.stream()
				.collect(Collectors.maxBy(Comparator.comparingLong(Employee::getEmpSalary)));

		System.out.println("Max Salary :" + maxSalary);
		
		System.out.println("============================================");
		Optional<Employee> minSalary = employeeList.stream()
				.collect(Collectors.minBy(Comparator.comparingLong(Employee::getEmpSalary)));

		System.out.println("Min Salary :" + minSalary);
		System.out.println("============================================");
		
		// max salary from each dept
		Map<String, Optional<Employee>> output = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment,
						Collectors.maxBy(Comparator.comparing(Employee::getEmpSalary))));

		output.forEach((key, value) -> System.out.println("max salary dept wise : " +key + value));
		System.out.println("============================================");
		
		//min salary from each dept
		Map<String, Optional<Employee>> minDept = employeeList.stream().
		collect(Collectors.groupingBy(Employee::getDepartment, 
				Collectors.minBy(Comparator.comparing(Employee::getEmpSalary))));
		minDept.forEach((key,value) -> System.out.println("min salary dept wise :"+key + value));
		// active and inactive list of employees
		Map<String, List<Employee>> activeInactive = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getActive));

		activeInactive.forEach(
				(key, value) -> System.out.println(key + "  " + value));
		System.out.println("============================================");

		// active and inactive counting
		Map<String, Long> activeInactiveCount = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getActive,
						Collectors.counting()));

		activeInactiveCount.forEach(
				(key, value) -> System.out.println(key + "  " + value));
		System.out.println("============================================");

		// employees count working in each dept

		Map<String, Long> countEmployee = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment,
						Collectors.counting()));

		countEmployee.forEach(
				(key, value) -> System.out.println(key + "  " + value));

		System.out.println("============================================");

		// print employee details working in each dept
		Map<String, List<Employee>> employeeDetails = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment));

		employeeDetails.forEach(
				(key, value) -> System.out.println(key + "  " + value));

		System.out.println("============================================");
		
		
				 employeeList.stream().filter(sal -> sal.getEmpSalary() >= 20000L)
						.collect(Collectors.groupingBy(Employee::getDepartment)).forEach((key, value) -> System.out.println(key + "  " + value));

				///employeeDetails1.forEach(
						//(key, value) -> System.out.println(key + "  " + value));

				System.out.println("============================================");
				List<Employee> collect = employeeList.stream().filter(emp -> emp.getDepartment().contains("IT") && emp.getEmpSalary() >= 25000L).collect(Collectors.toList());
				System.out.println("Double filter Employee : " + collect);
				
				employeeList.stream().filter(sal -> sal.getEmpSalary() >= 25000L)
							.collect(Collectors.groupingBy(Employee::getDepartment)).forEach((key,value) -> System.out.println(key + "  " + value));
	
				Optional<Long> findFirst2 = employeeList.stream().map(Employee::getEmpSalary).distinct()
														.sorted(Collections.reverseOrder()).skip(1).findFirst();
				findFirst2.ifPresent(sal -> System.out.println(sal));
				
				//employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment), Collectors.collectingAndThen(null, null))
	
				//grouping by employee age and counting no employees to particular age
				Map<Integer, Long> coll = employeeList.stream().collect(Collectors.groupingBy(Employee::getAge, Collectors.counting()));
				System.out.println(coll);
	}

	public static void createEmployeeList(List<Employee> employeeList) {

		employeeList
				.add(new Employee(101, "Pavan", 25, "N", "IT", 2020, 25000L));
		employeeList
				.add(new Employee(102, "Raju", 22, "Y", "HR", 2016, 15700L));
		employeeList
				.add(new Employee(103, "Varun", 26, "N", "IT", 2022, 10900L));
		employeeList.add(
				new Employee(104, "Charan", 22, "Y", "Sales", 2017, 45000L));
		employeeList.add(
				new Employee(105, "Kalyan", 21, "N", "Infra", 2020, 18700L));
		employeeList
				.add(new Employee(106, "Mahesh", 28, "Y", "IT", 2020, 32400L));
		employeeList
				.add(new Employee(107, "Teja", 29, "N", "HR", 2012, 21000L));
		
	}

}
