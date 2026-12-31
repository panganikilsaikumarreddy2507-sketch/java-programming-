
 import java.util.*;
 
class Person {
	String name,city,qualification,specification,college;
	int age;
	void getDetails() {
		Scanner sc=new Scanner(System.in);
		System.out.print("name :");
		name=sc.nextLine();
		System.out.print("\nage :");
		age=sc.nextInt();
                sc.nextLine();
		System.out.print("\ncity :");
		city=sc.nextLine();
		System.out.print("\nqualification :");
		qualification=sc.nextLine();
		System.out.print("\nspecification :");
		specification=sc.nextLine();
		System.out.print("\ncollege:");
		college=sc.nextLine();
		sc.close();
	}
	void displayPersonalDetails() {
		System.out.println("name: "+name);
		System.out.println("age: "+age);
		System.out.println("city: "+city);
		
		
}
	void displayQualificationDetails() {
		System.out.println("qualification: "+qualification);
		System.out.println("specification: "+specification);
		System.out.println("college: "+college);
	}}
class PersonalDetails{
	public static void main(String[] args) {
		Person ob =new Person();
		ob.getDetails();
	    ob.displayPersonalDetails();
	    ob.displayQualificationDetails();
		
	}
}

	


