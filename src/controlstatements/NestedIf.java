package controlstatements;

public class NestedIf {
	public static void main(String[] args) {
	int age=20,weight=54;
	if(age>18) {
		if(weight>50) {
			System.err.println("eligible for blood donation");
		}
		else {
			System.out.println("not eligible - under weight");
		}
	}
	else {
		System.out.println("not eligible - age not eligible");
		}
	}
}
