import java.util.Scanner;
class Division
{
	public static void main(String[] args)
	{
     Scanner sc = new Scanner (System.in);

      System.out.println("Enter the first number:");
      int a = sc.nextInt();

      System.out.println("Enter the second number:");
      int b = sc.nextInt();

      try{

      int c=a/b;

      }
      catch(Exception e)
      {

      System.out.println("can not able to divide by zero");

      System.out.println(e);

      }
      sc.close();

	}
}