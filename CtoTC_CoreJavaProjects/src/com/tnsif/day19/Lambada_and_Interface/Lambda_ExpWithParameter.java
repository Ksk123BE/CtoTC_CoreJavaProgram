package com.tnsif.day19.Lambada_and_Interface;
import java.util.function.Function;
import java.util.stream.Stream;

public class Lambda_ExpWithParameter {

	public static void main(String[] args)
	{
		Message m1=(name)->{
		  System.out.println("This is" +name);
		};
		m1.greet(" Kirutika");
		Cube c=(a)-> {
			return (a*a*a);
		};
		System.out.println("Cube of 9 is:"+c.calculate(9));
		
		Cube c1=(a)->a*a*a;
		System.out.println("Cube of 3 is:"+c1.calculate(3));
		
		Stream<Integer> stream=Stream.of(10,20,30,40,50,60,70);
		Function<Integer, Integer> sqr=(n)->n*n;
		stream.map(sqr).forEach(System.out::println);
		
		IsOdd o=(a) ->a%2 !=0 ? true:false;
		
		System.out.println("Is 9 Odd Number?:"+o.checkOdd(9));
		System.out.println("Is 24 Odd Number?:"+o.checkOdd(24));
	}
}
	
		
