package practice_Array;

public class sumOfDiagonalOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [][] matrix = {
				              { 1,2,3 },
			               	  { 4,5,6 },
				              { 7,8,9 }
			               };
		int sum=0;
		for(int i=0;i<matrix.length;i++)
		{
			for(int j=0;j<matrix.length;j++)
			{
				if(i==j)
				{
					sum=sum+matrix[i][j];
				}
			}
		}
		
		System.out.println("The sum of Diagaonal of 3X3 matrice is = " + sum);

	}

}
