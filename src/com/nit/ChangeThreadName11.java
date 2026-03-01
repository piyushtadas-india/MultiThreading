package com.nit;

// can we change main thread name = yes by using setName(" ")
class ChangeThreadName11 {
	void divide() {
		int a = 100, b = 0, c;
		c = a / b;
		System.out.println(c);
	}

	public static void main(String[] args) {
	
		// Thread.currentThread().getName();
		// Exception in thread "main" 
		
		Thread.currentThread().setName("Ram");
		//Exception in thread "ram" java.lang.ArithmeticException: / by zero
		
	// we can change "main" name by using setName("Ram");
		
		ChangeThreadName11 t2 = new ChangeThreadName11();
		t2.divide();
	}
}