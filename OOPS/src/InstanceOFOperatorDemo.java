class Fruit {
	
};
public class InstanceOFOperatorDemo {
	public static void main(String[] args) {
	  
		InstanceOFOperatorDemo a = new InstanceOFOperatorDemo();
		
		Object o = new Object();
		String str = "Mubeen";
		Throwable t = new Throwable();
		
		// System.out.println(a instanceof Fruit);
		System.out.println(a instanceof Object);
		System.out.println(str instanceof Object);
		System.out.println(o instanceof Throwable);
		System.out.println(t instanceof Throwable);
	}

}

/*  The instanceof operator is used to check whether an object belongs to a particular class or interface.
It returns true or false.

*Syntax : object instanceof ClassName

*Why Do We Use instanceof?

To check object type at runtime

To avoid ClassCastException

Commonly used before downcasting

Works with inheritance & interfaces
*/