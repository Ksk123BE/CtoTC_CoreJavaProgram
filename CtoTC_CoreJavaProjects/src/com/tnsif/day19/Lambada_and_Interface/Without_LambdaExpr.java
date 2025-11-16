package com.tnsif.day19.Lambada_and_Interface;

public class Without_LambdaExpr {
	public static void main(String[] args) {
		
		IStatement s=new IStatement() {
			public String show()
			{
				return "Welcome To Lambda Exp";
			}};
			System.out.println(s.show());
		
	}

}
