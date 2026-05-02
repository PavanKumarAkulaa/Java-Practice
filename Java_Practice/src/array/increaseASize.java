package array;

public class increaseASize {
	
	public static void main(String[] args) {
		
		int A[] = {2,4,5,6,7};
		
		System.out.println("Length of A ::" + A.length);
		
		int B[] = new int[10];  
		
		for(int i=0; i<A.length;i++) {
			B[i]=A[i];
		}
		
		A=B;
		System.out.println("Length of A::"+ A.length);
		
		
		  for(int x:B) {
		  System.out.print(x + ",");
		  }
		 
	}

}
