import java.util.Scanner;
public class Swap{
  public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.print("enter first number");
int m1=sc.nextInt();
System.out.print("enter first number");
int m2=sc.nextInt();
m1=m1+m2;
m2=m1-m2;
m1=m1-m2;
System.out.println("x="+m1+" "+"y="+m2);
sc.close();
}
}