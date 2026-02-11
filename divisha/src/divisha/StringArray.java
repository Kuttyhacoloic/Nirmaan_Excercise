package divisha;
import java.util.*;

public class StringArray 
{
	public static void main(String[] args ) {
		
	String [] a=new String[5];
	Scanner sc = new Scanner(System.in);
	{
	
		for(int i=0;i<a.length;i++) 
	    {		
			System.out.printf("enter the %d name:",i+1);
		    a[i]=sc.nextLine();
	    }
		System.out.println("names in the array:");
		
		for(String S:a) 
		{
			System.out.println(S);
	    }
	
		char ch='M';
		System.out.println(" The names contain "+ch+":");
		for(int j=0;j<a.length;j++) 
	    {
		
			if(a[j].charAt(0)==ch) 
		    {
				System.out.println(a[j]);
		    }
	    }
	
	}
}
}	


