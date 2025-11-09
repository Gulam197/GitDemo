package practice_Array;

public class factorailCal {
	
	int recurfact(int x)
	{
		if(x==1||x==0) {
			return 1;
		}
		else {
			return x*recurfact(x-1);
		}
	}
	
	/*static int doFact(int x)
	{
		int prod=1;
		if(x==0||x==1)
		{
			return 1;
		}
		else {
			for(int i=1;i<=x;i++)
			{
				prod*=i;
			}
			return prod;
		}
	}*/

	public static void main(String[] args) {
		
//		int result=factorailCal.doFact(4);
//		System.out.println(result);
		factorailCal f=new factorailCal();
		int result=f.recurfact(6);
		System.out.println(result);
	
	}

}
