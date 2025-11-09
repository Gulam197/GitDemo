package method;

public class factorial {
	static int result;
	static int calFac(int x)
	{
		result = 1;
		if(x==0||x==1)
		{
			return 1;
		}
		else
		{
			for(int i=1;i<=x;i++)
			{
				result=result*i;
			}
			return result;
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.out.println(factorial.calFac(3));

	}

}
