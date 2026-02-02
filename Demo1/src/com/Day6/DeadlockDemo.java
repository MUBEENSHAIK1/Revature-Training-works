package com.Day6;
class BookingSystem{
	private final Object roomlock = new Object();
	private final Object paymentLock = new Object();
	
	public void bookRoomThenPay() {
		synchronized (roomlock) {
			synchronized (paymentLock) {
				System.out.println("Booked room & Paid");
			}
		}
	}
	
	public void payThenBookRoom() {
		synchronized (roomlock) {
			synchronized (paymentLock) {
				System.out.println("Paid & booked Room");
			}
			
		}
	}
	
	private void sleep(long ms) {
		try {
			Thread.sleep(ms);
		}catch(InterruptedException ignored) {
			
		}
	}
}


public class DeadlockDemo {
	public static void main(String[] args) {
		BookingSystem bs = new BookingSystem();
		
		Thread t1 = new Thread(bs::bookRoomThenPay, "T1");
		Thread t2 = new Thread(bs :: payThenBookRoom ,"T2");
		
		t1.start();
		t2.start();
	}

}
