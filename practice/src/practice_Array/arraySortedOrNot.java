package practice_Array;

public class arraySortedOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {0,1,2,6,4,8};
		boolean sorted=true;
		for(int i=0;i<arr.length-1;i++)
		{
			if(arr[i]>arr[i+1])
			{
				sorted=false;
				break;
			}
		}
		
            if(sorted) {
            	System.out.println("sorted!");
            }
            else {
            	System.out.println("no sorted!");
            }
	}

}
