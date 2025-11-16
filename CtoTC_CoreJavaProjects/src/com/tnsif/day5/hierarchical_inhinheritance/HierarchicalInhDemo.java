package com.tnsif.day5.hierarchical_inhinheritance;

public class HierarchicalInhDemo 
{
	public static void main(String[] args)
	{
        System.out.println("--- Employee Details ---");
        Employee e = new Employee("Kirutika", "Chennai", 10964, 67000f);
        e.showEmployee();

        System.out.println("\n--- Student Details ---");
        Student s = new Student("Varshini", "Villpuram", "FE", 88.5f);
        s.showStudent();
    }
	}


