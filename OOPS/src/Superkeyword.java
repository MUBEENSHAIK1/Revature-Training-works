

class parent{
	void m1() {
		System.out.println("Parent class method");
	}
}

class child extends parent {
	void m1() {
		System.out.println("child class method m1");
	}
	void m2() {
		this.m1();
		System.out.println("child class method m2");
		super.m1();
	}
}
public class Superkeyword {
public static void main(String[] args) {
	
	child c = new child();
	c.m2();
	
	
}
}
