package Day7pattern;
import java.util.*;
public class pattern
{
public static void main (String [] args)
{
	Scanner sc=new Scanner (System.in);
	System.out.println("Enter a number : ");
	int n= sc.nextInt();
	for (int i=1;i<=n;i++)
	 {
	 for (int star=1;star<=i;star++){
		System.out.print("*");
	   }
	 System.out.println();
	 }
}
}	
