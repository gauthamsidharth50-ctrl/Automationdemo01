package oops;

import java.util.Scanner;

class Employee extends Member{
	String memberSpecialization;
	
	public void employeeMethod() {
		System.out.println(memberSpecialization);
	}
}

class Manager extends Member{
	String department;
	
	public void managerMethod() {
		System.out.println(department);
	}
}

public class Member {
	String name;
	int age;
	long phoneNo;
	String address;
	int salary;
	
	public void printDetails() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(phoneNo);
		System.out.println(address);
		System.out.println(salary);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		Employee obj1=new Employee();
		Manager obj2=new Manager();
		
		System.out.println("enter memeber specialization: ");
		obj1.memberSpecialization=sc.nextLine();
		System.out.println("enter name: ");
		obj1.name=sc.nextLine();
		System.out.println("enter age: ");
		obj1.age=sc.nextInt();
		System.out.println("enter phone number: ");
		obj1.phoneNo= sc.nextLong();
		sc.nextLine(); 
		System.out.println("enter address: ");
		obj1.address=sc.nextLine();
		System.out.println("enter salary: ");
		obj1.salary=sc.nextInt();
		sc.nextLine(); 
		
		System.out.println("enter memeber specialization: ");
		obj2.department=sc.nextLine();
		System.out.println("enter name: ");
		obj2.name=sc.nextLine();
		System.out.println("enter age: ");
		obj2.age=sc.nextInt();
		System.out.println("enter phone number: ");
		obj2.phoneNo= sc.nextLong();
		sc.nextLine(); 
		System.out.println("enter address: ");
		obj2.address=sc.nextLine();
		System.out.println("enter salary: ");
		obj2.salary=sc.nextInt();
		sc.nextLine(); 
		
		obj1.employeeMethod();
		obj2.managerMethod();
		obj1.printDetails();
		obj2.printDetails();
		
	}

}
