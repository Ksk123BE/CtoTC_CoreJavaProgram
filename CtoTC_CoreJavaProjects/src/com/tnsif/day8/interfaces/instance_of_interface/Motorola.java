package com.tnsif.day8.interfaces.instance_of_interface;

public class Motorola implements Phone {
	@Override
	public void call() {
		System.out.println("Calling using Motorola");	
	}
	@Override
	public void sms() {
		System.out.println("Messaging using Motorola");	
	}

}
