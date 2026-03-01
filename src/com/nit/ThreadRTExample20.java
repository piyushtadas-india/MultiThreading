package com.nit;

// Thread for Admission Process
class TakeAdminsn extends Thread {
    public void run() {
        try {
            System.out.println("admisn start");
            Thread.sleep(3000);
            System.out.println("You have taken the admisn successfully");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

// Thread for Fee Deposit Process
class DepositFee extends Thread {
    public void run() {
        try {
            System.out.println("Depositing start");
            Thread.sleep(3000);
            System.out.println("You have Deposited the fee successfully");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

// Thread for Taking Roll Number
class TakeRollNo extends Thread {
    public void run() {
        try {
            System.out.println("Take roll no");
            Thread.sleep(3000);
            System.out.println("Now you can sit in exams....");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

// Main class
public class ThreadRTExample20 {
    public static void main(String[] args) throws InterruptedException
     {
        TakeAdminsn tt1 = new TakeAdminsn();
        tt1.start();
         
        tt1.join();
         
        DepositFee tt2 = new DepositFee();
        tt2.start();
        
        tt2.join();

        TakeRollNo tt3 = new TakeRollNo();
        tt3.start();
    }
}
