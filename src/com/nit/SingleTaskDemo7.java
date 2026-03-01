package com.nit;


// performing single task from single thread

class Sam extends Thread
{
	public void run()
	{
		System.out.println("hi");
	}
}

public class SingleTaskDemo7
{
	public static void main(String[] args) {
		
		Sam mys = new Sam();
		mys.start();
		
		
	}
}

