package com.Day5.MultithredingDemo;
class paymentTask extends Thread {
	public void run() {
		System.out.println("Payment started");
		try {
			Thread.sleep(2000);
		} catch (Exception e) {
			
		}
		System.out.println("Payment completed");
	}
}

class InvoiceTask extends Thread {
	public void run() {
		System.out.println("Invoice generated!........");
		
	}
	
}
public class MultiThreadwithJoin {
	public static void main(String[] args) throws InterruptedException{
		paymentTask payment = new paymentTask();
		InvoiceTask invoice = new InvoiceTask();
		
		payment.start();
		payment.join();    //until payment finishes waits
		invoice.start();
	}

}
