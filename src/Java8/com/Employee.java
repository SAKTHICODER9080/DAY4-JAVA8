package Java8.com;

public class Employee {
	
	private String name;
	private String department;
	private double salary;
	
	public Employee(String name,String department,double salary) {
		this.name=name;
		this.department=department;
		this.salary=salary;
	}
	
	public String getname() {
		return name;
	}
	public String getdepartment() {
		return department;
	}
	
	public double getsalary() {
		return salary;
	}
	
	public void Displayinfo() {
		System.out.println("Name: " + name +
			    " | Dept: " + department +
			    " | Salary: ₹" + salary);
	}
	

}
