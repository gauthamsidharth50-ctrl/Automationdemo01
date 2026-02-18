package objectmethodpkg;

public class Employee {
	int empId;
	String empName;
	int salary;
	String empDesgn;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee obj1=new Employee();
		Employee obj2=new Employee();
		Employee obj3=new Employee();
		
		
		obj1.empId=101;
		obj1.empName="jaida";
		obj1.salary=25000;
		obj1.empDesgn="tester";
		
		obj2.empId=102;
		obj2.empName="alaina";
		obj2.salary=23000;
		obj2.empDesgn="developer";
		
		obj3.empId=103;
		obj3.empName="jinsa";
		obj3.salary=30000;
		obj3.empDesgn="ui/ux developer";
		
		obj1.empDetails();
		obj2.empDetails();
		obj3.empDetails();
		
//		System.out.println(obj1.empId);
//		System.out.println(obj1.empName);
//		System.out.println(obj1.salary);
//		System.out.println(obj1.empDesgn);
//		System.out.println();
//		
//		System.out.println(obj2.empId);
//		System.out.println(obj2.empName);
//		System.out.println(obj2.salary);
//		System.out.println(obj2.empDesgn);
//		System.out.println();
//		
//		System.out.println(obj3.empId);
//		System.out.println(obj3.empName);
//		System.out.println(obj3.salary);
//		System.out.println(obj3.empDesgn);
//		System.out.println();
	}
	
	public void empDetails() {
		System.out.println(empId);
		System.out.println(empName);
		System.out.println(salary);
		System.out.println(empDesgn);
		System.out.println();
	}

}
