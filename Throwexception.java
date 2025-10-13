import java.util.Scanner;
class Throwexception {
	static void validate(int age)
	{

	if(age<18)
	{
		throw new ArithmeticException("Not valid");
	}
	else
	{
		System.out.println("Eligible");
	}

	}
	public static void main(String[] args){

	Scanner sc = new Scanner(System.in);
	System.out.println("Enter your age: ");
	int age = sc.nextInt();
	validate(age);

	try
	 {

		validate(age);
	}
	catch(ArithmeticException e)
	{
		System.out.println("Exception caught");
	}

	}
}
