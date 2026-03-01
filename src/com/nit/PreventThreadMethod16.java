package com.nit;
// prevent thread execution method
// sleep() :- pause the current running thread for the provided time period
// yield() :-
// join()  :- 
class Myfour extends Thread {
	public void run() {
		
		try {
			for (int i = 1; i <= 10; i++) {
				System.out.println(i);
				
				Thread.sleep(1000);
			}
		} catch (Exception e) {

			e.printStackTrace();
			System.out.println(e);
		}
	}
}


class PreventThreadMethod16 {
	public static void main(String[] args) {
		Myfour m4 = new Myfour();
		m4.start();

	}
}