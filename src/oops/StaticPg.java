package oops;

public class StaticPg {
	int stId;
	String stName="jaida";
	static String company="Luminar";
	final double pi=3.14;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StaticPg obj1=new StaticPg();
		System.out.println(company);
		System.out.println(obj1.pi);
		System.out.println(obj1.stName);
	}

}
