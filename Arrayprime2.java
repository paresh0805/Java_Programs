import java.io.*;
class Arrayprime2
{
	public void dprime() throws IOException
	{
		
	int m1[] =new int[200];
	int j;
	
	
	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	System.out.println("Enter 10 integer numbers -\n");
	for(int i=0;i<10;i++)
	{
		m1[i]= Integer.parseInt(br.readLine());
		
	}
	System.out.println("\n\nPrime numbers in the entered array as follows : \n");
        for(int i=0;i<10;i++)
	{
		for( j=2;j<=m1[i];j++)
		{
			if(m1[i]%j==0)
			{
				break;
			}
		
		}	
			if(m1[i]==j)
			{
				System.out.print(m1[i]+"\t");
			}
		
		
	}

	System.out.println("\n\nComposite numbers in the entered array as follows : \n");
	
        for(int i=0;i<10;i++)
	{
		for( j=2;j<m1[i];j++)
		{
			if(m1[i]%j==0)
			{
				
				System.out.print(m1[i]+"\t");
				break;			
			}
		
		}	
		
	}

	
	
	
	}

	public static void main(String args[]) throws IOException
	{
	
		Arrayprime2 ar=new Arrayprime2();
		ar.dprime();
	
		
	
	}




}