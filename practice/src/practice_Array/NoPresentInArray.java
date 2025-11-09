package practice_Array;

public class NoPresentInArray {

	public static void main(String[] args) {
		// to check the given no is present or not in an array list
		
		int arr[] = {3,4,5,6,8,10,50};
		int no=0;
		boolean isInArray = false;
		
		for(int e:arr)
		{
			if(no==e)
			{
				isInArray=true;
			}
		}
		
		if(isInArray)
		{
			System.out.println("No. is Present!");
		}
		else
		{
			System.out.println("Not Present!");
		}
		
//		calculate the sum av. of all students phys marks
		
//		int[] marks= {45,67,87,57,90};
//		int sum=0;
//		for(int ele:marks)
//		{
//			sum=sum+ele;
//		}
//		
//		double avg=(sum/marks.length);
//		System.out.println(avg);

	}

}
