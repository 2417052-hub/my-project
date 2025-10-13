import java.util.Scanner;
class Exception{
public static void main(String args[]){
	Scanner sc = new Scanner (System.in);
	int r,num1,num2;
	System.out.println("Enter the two numbers: ");
    num1 = sc.nextInt();
	num2 = sc.nextInt();

	try{
	r=num1/num2;

    }

    catch(ArithmeticException e){
    	System.out.println("Divide by zero exception");
    }

}
}