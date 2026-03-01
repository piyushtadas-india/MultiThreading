package com.nit;

// Daemon thread methods
// isDaemon :- check daemon thread or not.
// setDaemon :- create daemon thread

 class DaemonDemo12 extends Thread
 {
	public void run()	
	{
		System.out.println("hi");
		System.out.println("child thread " + Thread.currentThread().isDaemon());
	}
	
	public static void main(String[] args) {
		DaemonDemo12 mtd = new DaemonDemo12();
		mtd.setDaemon(true);
		mtd.start();
		
		System.out.println("Main thread " + Thread.currentThread().isDaemon());
	}
 }
 
 