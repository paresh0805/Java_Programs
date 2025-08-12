import java.io.*;
class Fibbonacci
{

	public static void main(String args[]) throws IOException
	{
	int a=0,b=1, s=0, n;
	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	System.out.println("Enter integer number -\n");
	n = Integer.parseInt(br.readLine());
	
	
	for(int i=0 ;i<=n;i++)
	{
		 s = a + b ;
		 System.out.print(s+"\t");
		 a = b;
		 b = s;
		 

	}
		
	
	}




}