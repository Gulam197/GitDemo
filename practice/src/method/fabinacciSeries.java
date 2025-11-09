package method;

public class fabinacciSeries {
	
	int fabSeri(int a,int b) {
		int result=0;
		System.out.print(a + " " + b +"->");
		for(int i=0;i<=4;i++) {
			
			result=a+b;
			a=b;
			b=result;
			System.out.print(" "+ result + " ");
				}	
		return result;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		fabinacciSeries fs=new fabinacciSeries();
		fs.fabSeri(0, 1); // Standard Fibonacci
         System.out.println("\n-----------------------");

        fs.fabSeri(1, 2); // Custom start
        System.out.println("\n-----------------------");
        fs.fabSeri(0, 2);
     //   System.out.println("\nLast term: " + res2);


	}

}
