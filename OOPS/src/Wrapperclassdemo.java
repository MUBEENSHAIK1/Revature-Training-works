
public class Wrapperclassdemo {
   public static void main(String[] args) {
	//Constructor converting string /primitive to wrapper object
	  Integer i = new Integer(10);
	  System.out.println(i);
	  System.out.println("----------------------");
	  //Value of()  converting primitive to wrapper
	  
	  Boolean b = new Boolean(true);
	  System.out.println(b);
	  System.out.println("--------------------");
	  
	  //toString()
	  
	  Integer i1 = new Integer(100);
	  System.out.println(i1.toString());
	  Float f1 = new Float(16.8575);
	  System.out.println(f1.toString());
	  
	  //xxxvalue()
	  System.out.println("----------------------");
	  Integer i2 =  Integer.valueOf(177);
	  System.out.println("Byte value :"+i2.byteValue());
	  System.out.println("Short value :"+i2.shortValue());
	  System.out.println("Int value :"+i2.intValue());
	  System.out.println("Long value :"+i2.longValue());
	  System.out.println("Float value :"+i2.floatValue());
	  
	  //parse()
	  System.out.println("---------------------------");
	  String str1 ="10";
	  String str2 ="30";
	  System.out.println(str1 +str2);
	  
	  int a =Integer.parseInt(str1);
	  float f2 = Float.parseFloat(str2);
	  System.out.println(a+f2);
	  
	  //tostring()
	  System.out.println("-----------------------");
	  
	  Integer i3 = new Integer(300);
	  System.out.println(i3.toString());
	  
	  Float f3 = new Float(44.66);
	  System.out.println(f3.toString());
	  
	  
	  String x1 ="677";
	  int x2 = Integer.parseInt(x1);
}
}
/* A Wrapper class is used to convert primitive data types into objects.*/