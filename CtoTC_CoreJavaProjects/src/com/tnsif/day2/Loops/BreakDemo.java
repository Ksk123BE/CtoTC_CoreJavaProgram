package com.tnsif.day2.Loops;
public class BreakDemo 
{
	public static void main(String args[])
	{	for (int i = 3; i < 10; i++)
		{
		if (i == 3)
			break;
		System.out.println(i);
		}
	}
}
//(nothing is printed) in output
/* why?
The loop starts with i = 3.
The first statement inside the loop:
if (i == 3) break;
Since i is 3, the condition is true.
The break statement executes immediately.
The next line:
System.out.println(i);
Never executes, because break exits the loop immediately.*/