package com.nit;

// without using synchronized 

class BookTrainSeat {
	int total_seats = 10;

	public void bookSeat(int seats, String name) {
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

class Mythrd extends Thread {
	BookTrainSeat bts;
	int seats;

	Mythrd(BookTrainSeat bts, int seats) {
		this.bts = bts;
		this.seats = seats;
	}

	public void run() {
		bts.bookSeat(seats, Thread.currentThread().getName());
	}
}

public class WithoutSynchronized23 {
	public static void main(String[] args) {

		BookTrainSeat bts = new BookTrainSeat();

		Mythrd deepak = new Mythrd(bts, 5);
		deepak.setName("Deepak");
		deepak.start();

		Mythrd amit = new Mythrd(bts, 3);
		amit.setName("amit");
		amit.start();

		Mythrd rahul = new Mythrd(bts, 4);
		rahul.setName("rahul");
		rahul.start();

	}
}

// output :- 
/*
 * rahul booked 4 seats successfully
 *  Deepak booked 5 seats successfully 
 *  amit booked 3 seats successfully 
 *  Total seats left : -2 
 *  Total seats left : 1
 *  Total seats left : 6
 */