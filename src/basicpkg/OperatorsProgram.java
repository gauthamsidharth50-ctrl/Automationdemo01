package basicpkg;

public class OperatorsProgram {

	public static void main(String[] args) {
		//Arithmetic operators
		int a=10,b=5;
		System.out.println("value of a+b= " +(a+b));
		System.out.println("value of a-b= " +(a-b));
		System.out.println("value of a*b= " +(a*b));
		System.out.println("value of a/b= " +(a/b));
		System.out.println("value of a%b= " +(a%b));

		//Relational operators
		int v1=20,v2=40;
		System.out.println("v1>v2= " + (v1>v2));
		System.out.println("v1<v2= " + (v1<v2));
		System.out.println("v1>=v2= " + (v1>=v2));
		System.out.println("v1<=v2= " + (v1<=v2));
		System.out.println("v1==v2= " + (v1==v2));
		System.out.println("v1!=v2= " + (v1!=v2));
		
		//Assignment operators
		int c=a;
		System.out.println("Value of c= "+c);
		System.out.println("a+=b= "+(a+=b));
		System.out.println("a-=b= "+(a-=b));
		System.out.println("a/=b= "+(a/=b));
		System.out.println("a*=b= "+(a*=b));
		System.out.println("a*=b= "+(a%=b));
		
		//Logical operators
		String username="jaida";
		String password="jaida123";
		System.out.println(username=="jaida" && password=="jaida123");
		System.out.println(username=="jaidafathima" && password=="jaida123");
		System.out.println(username=="jaida" && password=="jaida12");
		System.out.println(username=="jaidafathima" && password=="jaida12");
		System.out.println(username=="jaida" || password=="jaida123");
		System.out.println(username=="jaidafathima" || password=="jaida123");
		System.out.println(username=="jaida" || password=="jaida12");
		System.out.println(username=="jaidafathima" || password=="jaida12");
		System.out.println(!(username=="jaida"));
		System.out.println(!(username=="jaidafathima"));
		System.out.println(!(password=="jaida123"));
		System.out.println(!(password=="jaida12"));
		
		//Unary operators
		int v3=10;
		System.out.println(v3++);
		System.out.println(++v3);
		System.out.println(v3--);
		System.out.println(--v3);
		
		//Ternary operator
		int c1=45,d1=35;
		String s1=c1>d1 ? "c1 is greater" : "d1 is greater";
		System.out.println(s1);

		
	}

}
