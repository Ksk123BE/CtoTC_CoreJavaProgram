package com.tnsif.day8.interfaces.instance_of_interface;

public class PhoneFactory {
	public static Phone createPhone(String company) {
		if (company.equalsIgnoreCase("Motorola"))
			return new Motorola();
		else if (company.equalsIgnoreCase("Airtel"))
			return new Airtel();
		return null;
	}

}
