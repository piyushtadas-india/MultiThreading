package com.nit;

//java provide 3 pre-defined priority
//  1 = MIN_PRIORITY
//  5 = NORM_PRIORITY
//  10 = MAX_PRIORITY
 
class MyThree extends Thread
{
	public void run()
	{
		System.out.println("hi");
	}
}
 class PriorityDemo15
 { 
	 public static void main(String[] args) {
		 MyThree mte = new MyThree();
		mte.start();
		mte.setPriority(Thread.MAX_PRIORITY);
		System.out.println(mte.getPriority());
	}
 }