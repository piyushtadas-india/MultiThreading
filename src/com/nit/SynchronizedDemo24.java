package com.nit;

//  using synchronized 

class BookTrainSeat1 {
	int total_seats = 10;

	synchronized void bookSeat(int seats, String name) {
		if (total_seats >= seats) {
			System.out.println(name + " booked  " + seats + " seats  successfully");
			total_seats = total_seats - seats;
			System.out.println("Total seats left : " + total_seats);
		} else {
			System.out.println(name + "sorry...!! seats not booked");
			System.out.println("Total seats left: " + total_seats);
		}
	}
}

class Mythrd1 extends Thread {
	BookTrainSeat1 bts;
	int seats;

	Mythrd1(BookTrainSeat1 bts, int seats) {
		this.bts = bts;
		this.seats = seats;
	}

	public void run() {
		bts.bookSeat(seats, Thread.currentThread().getName());
	}
}

public class SynchronizedDemo24 {
	public static void main(String[] args) {

		BookTrainSeat1 bts = new BookTrainSeat1();

		Mythrd1 deepak = new Mythrd1(bts, 5);
		deepak.setName("Deepak");
		deepak.start();

		Mythrd1 amit = new Mythrd1(bts, 3);
		amit.setName("amit");
		amit.start();

		Mythrd1 rahul = new Mythrd1(bts, 4);
		rahul.setName("rahul");
		rahul.start();

	}
}

