package objectmethodpkg;

public class Employee2 {
	int empId;
	String empName;
	static String institute= "luminar";
	
	public Employee2(int empId,String empName) {
		
		this.empId=empId;
		this.empName=empName;
	}
	
	public void printDetails() {
		
		System.out.println(empId);
		System.out.println(empName);
		System.out.println(institute);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee2 obj1=new Employee2(101,"jaida");
		obj1.printDetails();
		Employee2 obj2=new Employee2(102,"jinsa");
		obj2.printDetails();
	}

}
