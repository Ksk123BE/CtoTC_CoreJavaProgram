package com.tnsif.day8.interfaces.instance_of_interface;

public class Airtel implements Phone {
@Override
public void call() {
	System.out.println("Calling using Airtel");	
}
@Override
public void sms() {
	System.out.println("Messaging using Airtel");	
}
}
