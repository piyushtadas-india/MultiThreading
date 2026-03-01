package com.nit;

class Mysthread extends Thread
{
	public void run()
	{
		System.out.println("hi");
	}
}

public class StartMethodDemo6
{
	public static void main(String[] args) {
		
		Mysthread mys = new Mysthread();
		mys.start();
		// mys.start(); 
		// it will provide an exception because we cannot start 1 thread 2 times.
	}
}

