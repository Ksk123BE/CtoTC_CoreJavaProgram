package com.tnsif.abstractexample;

public class CompanyDemo {

	public static void main(String[] args) {
		Employee e1=new Manager();
		e1.attendance();
		e1.work();
		System.out.println("--------------------------------");
		
		Employee e2=new Developer();
		e2.attendance();
		e2.work();

	}

}
