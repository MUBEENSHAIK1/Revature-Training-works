

public class Autoboxingdemo {
public static void main(String[] args) {
	
	Integer a = new Integer(144);
	int i = a;
	int y = 444;
	Integer yobj =y;
	
	System.out.println("a value :"+a);
	System.out.println(a.getClass().getName());
	System.out.println("y data type :"+yobj.getClass().getName());
	System.out.println("I value :"+i);
	System.out.println(((Object)i).getClass().getName());
	
	float f = 10.66f;
	Float f1 = new Float(f);
	System.out.println(f1);
	
	Float f2 = new Float("10");
	System.out.println(f2);
	
	Float f3 = new Float("ten");
	System.out.println(f3);
	
	Integer i1 = new Integer(44);
	System.out.println(i1);
	
	Integer i2 = new Integer("two");
	System.out.println(i2);
	
	
}
}
/* Automatic conversion from primitive → wrapper object*/