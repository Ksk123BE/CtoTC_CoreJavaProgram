package com.tnsif.day19.Lambada_and_Interface;

public class Lambda_Without_Parameter {
	public static void main(String[] args) {
		IStatement s=() ->{return "Gud Morning!";};
		System.out.println(s.show());
	}
	
}
