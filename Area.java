import java.util.Scanner;
public class Area{
  static final float PI = 3.414f;
  public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.print("enter radius");
  double r=sc.nextDouble();
  double area = Area.PI*r*r;
  System.out.printf("area of a circle %.2f%n",area);
  sc.close();
}
} 