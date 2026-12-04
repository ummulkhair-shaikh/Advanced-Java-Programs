import java.Scanner.*;
class E
{
    public static void main(String args[])
    {
        int a;
        int b;
        Scanner sc= new Scanner (System.in);
        a= sc.nextInt();
        b=sc.nextInt();
        System.out.println("a= "+a);
        System.out.println("b= "+b);
        System.out.println("Addition= "+(a+b));
        sc.close();
    }

}