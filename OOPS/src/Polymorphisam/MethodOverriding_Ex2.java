package Polymorphisam;
class payment {
	void pay (double amount) {
		System.out.println("Processesing genric payment $"+amount);
	}
	
}

class Creditcardpayment extends payment {
	void pay (double amount) {
		System.out.println("Processesing credit card payment $"+amount);
		System.out.println("Step : validate card -> Ask otp -> deduct amount");
	}
}

class UPIpayment extends payment {
	void pay (double amount) {
		System.out.println("Processing UPI payment $"+amount);
		System.out.println("Step: Verify UPI ID -> Enter PIN -> Transfer amount");
	}
}

class Cashondelivery extends payment {
	void pay (double amount) {
		System.out.println("Cash on delivery $"+amount);
		System.out.println("Step : Delivery item -> Collect cash");
	}
}
public class MethodOverriding_Ex2 {
	public static void main(String[] args) {
		
		payment p =new payment();
		p.pay(10000);
		
		System.out.println("-----------");
		
		payment p1 = new Creditcardpayment();
		p1.pay(3000);
		
		System.out.println("--------------");
		
		payment p2 = new UPIpayment();
		p2.pay(4000);
		
		System.out.println("--------------");
		
		payment p3 = new Cashondelivery();
		p3.pay(5000);
	}
	

}
