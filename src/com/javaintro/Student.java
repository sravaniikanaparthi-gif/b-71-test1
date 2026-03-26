package com.javaintro;

public class Student {
	 int rollNumber;
	 String name;
	 String email;
	String address;

	public static void main(String[] args) {
		System.out.println("student details");
		System.out.println("---------------student 1------------------");
		Student s1= new Student();
		s1.rollNumber=535;
		s1.name="sravani";
		s1.email="sravani@gmail.com";
		s1.address="mandapeta";
		System.out.println("rollNumber:"+ s1.rollNumber);
		System.out.println("name:"+ s1.name);
		System.out.println("eamil:"+ s1.email);
		System.out.println("address:"+ s1.address);
		System.out.println("-------------student 2------------");
		Student s2= new Student();		
		s2.rollNumber=547;
		s2.name="ruchitha";
		s2.email="ruchitha@gmail.com";
		s2.address="lolla";
		System.out.println("rollNumber:"+ s2.rollNumber);
		System.out.println("name:"+ s2.name);
		System.out.println("eamil:"+ s2.email);
		System.out.println("address:"+ s2.address);
		System.out.println("-------------student 3------------");
		Student s3= new Student();		
		s3.rollNumber=503;
		s3.name="Mounika";
		s3.email="mounikaa@gmail.com";
		s3.address="lolla";
		System.out.println("rollNumber:"+ s3.rollNumber);
		System.out.println("name:"+ s3.name);
		System.out.println("eamil:"+ s3.email);
		System.out.println("address:"+ s3.address);
		
	
	
		
		
		
		
		
		
		
		// TODO Auto-generated method stub

	}

}
