package com.tnsif.day12.Thread;

public class RunnableDemo {

	public static void main(String[] args) {
		UsingRunnable task=new UsingRunnable();
		Thread t1=new Thread(task);
		t1.start();
	}

}
