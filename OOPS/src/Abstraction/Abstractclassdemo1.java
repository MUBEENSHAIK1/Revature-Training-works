package Abstraction;

abstract class Test {
	abstract void m1();
	abstract void m2();
	abstract void m3();
}

abstract class abstractdemo1 extends Test {
	void m1 () {
		System.out.println("M1-method");
	}
	
	void m2() {
		System.out.println("M2-Method");
	}
}

 class AbstractDemo extends abstractdemo1{

	@Override
	void m3() {
		System.out.println("M3-method");
		
	}
	
}
public class Abstractclassdemo1 {

	public static void main(String[] args) {
		AbstractDemo ad = new AbstractDemo();
		ad.m1();
		ad.m2();
		ad.m3();

	}

}
