package com.nit;
// Simple Method 

// run() :- run by the thread when it executes
// start() :-
// currentThread() :- Returns the Thread object for the current thread.
// isAlive()  :-  Returns true if this thread is alive.

 class SimpleMethod10 extends Thread
{
	public void run()
	{
		System.out.println("hi ");
		System.out.println("1 : "+ Thread.currentThread().getName());
	}
	
	public static void main(String[] args) 
	{ 
		SimpleMethod10 t1 = new SimpleMethod10();
		t1.start();
		System.out.println("2  : "+ t1.currentThread().getName());
		
		System.out.println(t1.isAlive());
		
	}
}
