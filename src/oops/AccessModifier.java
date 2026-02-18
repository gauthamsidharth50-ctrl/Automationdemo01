package oops;

class AccessDemo {

    private int a = 10;
    int b = 20;         
    protected int c = 30;
    public int d = 40;

    public void display1() {
        System.out.println("Private: " + a);
        System.out.println("Default: " + b);
        System.out.println("Protected: " + c);
        System.out.println("Public: " + d);
    }
    private void display2() {
    	 System.out.println("Private: " + a);
         System.out.println("Default: " + b);
         System.out.println("Protected: " + c);
         System.out.println("Public: " + d);
    }
}

public class AccessModifier extends AccessDemo{
	
	public void show() {
		System.out.println(c);
	}
    public static void main(String[] args) {
        AccessDemo obj = new AccessDemo();
        AccessModifier obj1=new AccessModifier();
        obj.display1();
        System.out.println(obj.b);
        // obj.display2(); cant access private methods or variables
        // obj.privateVar;
        obj1.show(); //can access protected variable if the class is inherited, In Java, protected members in a subclass must be accessed using the subclass object, not a parent object.
        //refer heirarchicalinheritance 
    }
}

