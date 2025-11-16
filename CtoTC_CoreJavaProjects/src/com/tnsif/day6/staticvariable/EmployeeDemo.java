package com.tnsif.day6.staticvariable;
public class EmployeeDemo 
{
	public static void main(String[] args)
  {
	// Creating employee objects
    Employee e1 = new Employee(101, "Kirutika");
    Employee e2 = new Employee(102, "Varshini");
    // Displaying details
    e1.display();
	e2.display();
    // Changing static variable
	Employee.company = "Zoho Corporation";
	System.out.println("\n After changing company name:");
	e1.display();
    e2.display();
  }
}

