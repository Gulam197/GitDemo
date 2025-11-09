package practice_Array;

public class toReverseAnArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {1,2,3,4,5,6};
		int l=a.length;
		int n=Math.floorDiv(l, 2);
		int temp;
		
		for(int i=0;i<n;i++)
		{
			temp=a[i];
			a[i]=a[l-1-i];
			a[l-1-i]=temp;
			
		}
		
		for(int ele:a)
		{
		System.out.print(ele + " ");
		}

	}

}
