package com.nit;

//without using thread concept ( we cannot extend "Thread " class on in this code

class PlayVideo1 {
	void executeVideo() {
		for (int i = 1; i <= 100; i++) {
			System.out.println("video is playing ");
		}
	}
}

class PlaySound1 {
	void executeSound() {
		for (int i = 1; i <= 100; i++) {
			System.out.println("Sound is playing ");
		}
	}
}

public class WithoutThread2 {
	public static void main(String[] args) {
		PlayVideo1 pv = new PlayVideo1();
		pv.executeVideo();

		PlaySound1 ps = new PlaySound1();
		ps.executeSound();
	}

}
