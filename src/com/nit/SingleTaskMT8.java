package com.nit;


// performing single task from multiple thread

// we can create multiple thread by using creating multiple instance(obj)

class MultiThread extends Thread
{
	public void run()
	{
		System.out.println("hi");
	}
}

public class SingleTaskMT8
{
	public static void main(String[] args) {
		
		MultiThread mys = new MultiThread(); // thread 
		mys.start();
		
		MultiThread mys2 = new MultiThread(); // thread
		mys2.start();
	}
}

