package com.tnsif.day12.Thread;

public class UsingRunnable implements Runnable {
public void run() {
	for(int i=1; i<=3; i++) {
		System.out.println("Running thread:"+i);
		try {
			Thread.sleep(500);
		} catch(InterruptedException e) {
			System.out.println("Thread Interrupted");
		}
	}
}
}
