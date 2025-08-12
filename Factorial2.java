import java.io.*;
class Factorial2
{
	public void disfact()throws IOException
	{
		
		int n,fact = 1;
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter integer number -\n");
		n = Integer.parseInt(br.readLine());
	
		for(int i=1;i<=n;i++)
		{
			fact = fact * i ;

		}
		
	
		System.out.println("The factorial of "+ n +" is "+fact);
		}

	public static void main(String args[]) throws IOException
	{
		Factorial2 f=new Factorial2();
		f.disfact();
	}




}