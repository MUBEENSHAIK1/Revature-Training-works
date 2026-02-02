
public class GarbageCollector {
    public void finalize() {
    	System.out.println("Garbage collection performed by JVM");
    }
	public static void main(String[] args) {
		GarbageCollector t1 = new GarbageCollector();
		GarbageCollector t2 = new GarbageCollector();
		
		System.out.println(t1);
		System.out.println(t2);
		
		t1 = null;
		t2 = null;
		
		System.out.println(t1);
		System.out.println(t2);
		System.gc();   //Requests JVM to run garbage collector.
	}
}

/* Garbage Collection (GC) is an automatic process in Java that removes 
 * unused objects from memory to free heap space.
 * 
  Why Do We Need Garbage Collection?

To avoid memory leaks

To free heap memory automatically

To improve application performance

Programmer does not need to manually deallocate memory
 * */
 


/* Reference set to null

obj = null;


✔ Reassigning reference

obj1 = obj2;


✔ Object created inside method

void show() {
    Test t = new Test();
} // t becomes eligible after method ends


✔ Anonymous object

new Test();*/