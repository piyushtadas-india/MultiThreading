package com.nit;

//by using  thread concept
//inherit "Thread" class
//Override "run" method
//Create an obj of class
//obj. start() call

// Hints :- in this code we extends Thread class
class PlayVideo extends Thread {
	public void run() {
		for (int i = 1; i <= 100; i++) {
			System.out.println("video is playing ");
		}
	}
}

class PlaySound extends Thread {
	public void run() {
		for (int i = 1; i <= 100; i++) {
			System.out.println("Sound is Executing ");
		}
	}
}

public class UsingThreadConcept3 {

	public static void main(String[] args) {
		PlayVideo pv = new PlayVideo();
		pv.start();

		PlaySound ps = new PlaySound();
		ps.start();
	}

}
