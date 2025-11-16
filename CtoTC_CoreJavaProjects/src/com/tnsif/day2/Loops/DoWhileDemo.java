package com.tnsif.day2.Loops;

public class DoWhileDemo {
	public static void main(String[] args) {
		int i = 11;
		do {
			System.out.println(i);
			i++;
		} while (i <= 1);
	}
}

/*Executes the loop body first.

Then checks the condition.

If the condition is true, it repeats the loop.

If the condition is false, it stops.

Always executes at least once.*/