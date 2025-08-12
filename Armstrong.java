import java.io.*;
import arthop.*;
class Armstrong
{

	public static void main(String args[]) throws IOException
	{
	int n, sum=0;
	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	System.out.println("Enter integer number -\n");
	n = Integer.parseInt(br.readLine());
	
	
	for(int m=n;m!=0;m/=10)
	{
		 sum += (m%10)*(m%10)*(m%10);

	}
		
	if(sum==n) 
	{
		System.out.println("The Entered number is an armstrong number .");
	}
		else{

			System.out.println("The Entered number is not an armstrong number .");
		    }




		Arrayprime2 ar=new Arrayprime2();
		ar.dprime();
	}




}