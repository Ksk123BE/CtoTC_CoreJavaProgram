package com.tnsif.day19.Interfaceexample;

public class Trainer implements College {
	@Override
	public void session() {
		System.out.println("Teaching Fllstack with Core Java");
	}
	
	@Override
	public void exam() {
		System.out.println("Conducting Core Java Exam");
		
		
	}

}
