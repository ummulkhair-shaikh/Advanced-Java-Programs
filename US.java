import java.util.Scanner.*;
class US
{ 
public static void main (String args[])
{
  int a;
  int b;
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter First Number: ");
  a= sc.nextInt();
  System.out.println("Enter Second Number: ");
  a= sc.nextInt();
  b=sc.nextInt();
  a=a+b;
  b=a-b;
  a=a-b;
  System.out.println("After Swapping Value: ");
  System.out.println("a= "+a);
  System.out.println("b= "+b);
  sc.close();
 }
}