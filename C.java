import java.util.Scanner;
class C 
{
  public static void main(String args[])
  {
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter a Character:");
    char ch=sc.next().charAt(0);
   
    System.out.println("Your character is:"+ch);
    sc.close();
  }
}
