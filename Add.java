import java.io.*;
class Add
{

	public static void main(String args[]) throws IOException
	{
	long a,b;
	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	System.out.println("Enter two integer numbers -\n");
	a = Long.parseLong(br.readLine());
	b = Long.parseLong(br.readLine());
	System.out.println("Addition of entered two numbers is "+ (a+b));
	}




}