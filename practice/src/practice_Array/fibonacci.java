package practice_Array;

public class fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub 0,1-->0+1=1
		int a=1;
		int b=1;
		int fibSeries=0;
		for(int i=0;i<=4;i++)
		{
			fibSeries=a+b;
			a=b;
			b=fibSeries;
			System.out.print(fibSeries+" ");
		}
		
	}
}
