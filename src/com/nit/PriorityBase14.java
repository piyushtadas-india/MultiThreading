package com.nit;

// Priority based method
// getPriority() : - used to get the Priority of thread.
// setPriority() : - used to set the Priority of thread.
 
class MyThd extends Thread
{
	public void run()
	{
		System.out.println("Hi : "+ Thread.currentThread().getName() );
		System.out.println("child thread priority : " + Thread.currentThread().getPriority());
	}
}
 class PriorityBase14
 { 
	 public static void main(String[] args) {
		MyThd myt = new MyThd();
		myt.start();
		
		Thread.currentThread().setPriority(9);
		System.out.println("hello : "+ Thread.currentThread().getName());
		System.out.println("main thread priority : " + Thread.currentThread().getPriority());
	}
 }