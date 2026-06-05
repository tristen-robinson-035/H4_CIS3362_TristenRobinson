import java.util.Scanner;
import java.util.ArrayList;
import java.lang.Math;

public class primrootcheck 
{
	public static void main(String[] args)
	{
		int n;
		Scanner sc = new Scanner(System.in);
		
		n = sc.nextInt();
		
		for (int loop=0; loop<n; loop++)
		{
			long p, g;
			p = sc.nextLong();
			g = sc.nextLong();
			
			
			if (isPrimRoot(p, g) == 1)
			{
				System.out.println("1");
			}
			else
			{
				System.out.println("0");
			}//end of ifs and elses
		}//end of for loop
		
		sc.close();
	}//end of main
	
	public static int isPrimRoot(long p, long g)
	{
		long[] ds = findFactors(p-1);
		
		//System.out.println(ds);
		
		long val;
		
		for(long d : ds)
		{
			
			long pwr = (p-1)/d;
			//long gpwr = (long) Math.pow(g, pwr);
			
			val = (long) Math.pow(g, pwr)%p;
			
			System.out.print(g+ " " +d + " " + p + " " + pwr + " " + val + ", ");
			if (val == 1) return 0;
		}
		System.out.println();
		
		// Put code here.
		// Just to make this compile.
		
		return 1;
	}//endprimroot
	
	public static long[] findFactors(long n)
	{
		if (n < 4)
		{
			if (n == 1) return new long[]{1};
			return new long[]{1, n};
		}
		
		ArrayList<Long> factors = new ArrayList<>();
		
		int biggestint = (int) Math.sqrt(n);
		long biggest = (long) biggestint;
		
		for (long i = 2; i<=biggest; i++)
		{
			if (n%i == 0)
			{
				//System.out.println(i + " " + (n/i) + ", ");
				factors.add(i);
				if (i != (n/i)) factors.add(n/i);
			}//end if
		}//end for
		
		factors.add(n);
		//System.out.println(n + ", ");
		
		return toArr(factors);
	}//emdfindfactors
	
	public static long[] toArr(ArrayList<Long> in)
	{
		long[] r = new long[in.size()];
		
		for (int i=0; i < r.length; i++)
		{
			r[i] = in.get(i).intValue();
		}
		
		return r;
	}//endtoarr
	
	/*** Other functions go here ***/


}
