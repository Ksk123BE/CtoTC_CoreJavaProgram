package com.tnsif.day8.interfaces.instance_of_interface;

public class Executor {

	public static void main(String[] args) {
		Phone p1=PhoneFactory.createPhone("Motorola");
		p1.call();
		p1.sms();
		
		p1=PhoneFactory.createPhone("Airtel");
		p1.call();
		p1.sms();

	}

}
