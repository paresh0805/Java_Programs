import java.io.*;
class Gcd
{

	public static void main(String args[]) throws IOException
	{
	int n1, n2, gcd=0;
	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	System.out.println("Enter first integer number -\n");
	n1 = Integer.parseInt(br.readLine());
	System.out.println("Enter second integer number -\n");
	n2 = Integer.parseInt(br.readLine());
	
	for(int i=1;i<=n1&&i<=n2;i++)
	{
		if(n1%i==0 && n2%i==0)
		{
			gcd = i;
		}

	}
		
	
	System.out.println("The GCD of "+ n1 +" and "+ n2 +" is "+ gcd);
	}




}