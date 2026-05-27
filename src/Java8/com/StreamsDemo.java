package Java8.com;

import java.util.ArrayList;
import java.util.List;

public class StreamsDemo {
public static void main(String[] args) {
	List<Employee>employees= new ArrayList<>();
	employees.add(new Employee("Sakthi", "IT",   75000));
	employees.add(new Employee("Kumar",  "HR",   45000));
	employees.add(new Employee("Lathika","IT",   60000));
	employees.add(new Employee("Priya",  "Finance", 90000));
	employees.add(new Employee("Swetha", "HR",      55000));
	
	System.out.println("===== All Employees =====");
	employees.forEach(emp->emp.Displayinfo());
	
	System.out.println("\n===== IT Department =====");
	employees.stream().filter(emp->emp.getdepartment().equals("IT"))
	.forEach(emp->emp.Displayinfo());
	
	System.out.println("\n===== Employee Names Only =====");
	employees.stream().map(emp->emp.getname()).forEach(name->System.out.println(name));
	
	long count =employees.stream().filter(emp-> emp.getsalary()>50000).count();
	System.out.println("\n===== Count (Salary > 50000) =====");
	System.out.println("Total "+count);
	
	System.out.println("\n===== Sorted by Salary =====");
	
	employees.stream().sorted((e1,e2)->(int)(e1.getsalary()-e2.getsalary())).forEach(emp->emp.Displayinfo());
	
	
	
	
}
}
