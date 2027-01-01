import java.util.*;

class AreaCaluculator {
 double area(float s){
   return s*s;
}
double area(double l, double b){
return l*b;
}
double area(double r){
return Math.PI*r*r;
}

}

class MethodOverloadingDemo {
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
AreaCaluculator ob=new AreaCaluculator();
System.out.print("enter side of a square:");
float side=sc.nextFloat();
System.out.println("the area of square:"+ob.area(side));
System.out.println("enter the length and breath  of a rectangle:");
double length = sc.nextDouble();
double breath = sc.nextDouble();
System.out.println("area of a rectangle :"+ob.area(length , breath));
System.out.println("enter side of a circle:");

double radius=sc.nextDouble();
System.out.println("area of a circle :"+ob.area(radius));

sc.close();}}






