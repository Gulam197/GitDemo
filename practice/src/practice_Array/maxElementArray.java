package practice_Array;

public class maxElementArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,4,100,32,25,60};
		int max=0;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
		}
		
		System.out.println("The Maximam no is " + max);

	}

}
