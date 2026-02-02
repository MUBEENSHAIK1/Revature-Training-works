package Polymorphisam;
class parent {
	void property() {
		System.out.println("Money +land+House");
	}
	
	void marry() {
		System.out.println("Black girl");
	}
}

class child extends parent {
	@Override
	void marry() {
		System.out.println("White girl/Red girl");
	}
}
public class MethodOverriding_ex1 {
	public static void main(String[] args) {
		
		child c = new child();
		
		c.property();
		c.marry();
		System.out.println("------------");
		
		parent p = new parent();
		p.property();
		p.marry();
		
		//parent child reference
		System.out.println("------------");
		parent p1 = new child();
		p1.property();
		p1.marry();     // while coming to p-c reference override applies
	}

}
