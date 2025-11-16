package com.tnsif.day5.hierarchical_inhinheritance;

public class Employee extends Person{
	
	int empId;
    float salary;

    public Employee(String name, String city, int empId, float salary) {
        super(name, city);
        this.empId = empId;
        this.salary = salary;
    }

    public void showEmployee() {
        showPerson();
        System.out.println("Emp ID: " + empId + ", Salary: " + salary);
    }
}
