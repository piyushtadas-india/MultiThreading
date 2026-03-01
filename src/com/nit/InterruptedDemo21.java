package com.nit;


class MThread3 extends Thread
 { 
	public void run()
	{
		try {
			for(int i=1; i<=5; i++)
			{
				System.out.println("hi : " +i);
				 Thread.sleep(1000);
			}
		} catch(Exception e)
		{
			System.out.println(e);
		}
	}
 }
	 
	
public class InterruptedDemo21 {
    public static void main(String[] args) throws InterruptedException
     { 
    	MThread3 m = new MThread3();
    	m.start();
    	
    	m.interrupt();
      }
}