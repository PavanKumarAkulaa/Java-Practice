package array;

public class reverseCopy {
	
	public static void main(String[] args) {
		
		int A[]= {3,4,5,66,7,53,2,12,54,23};
		
		int B[] = new int[10];
		
		for(int i = A.length-1,j=0;i>=0;i--,j++) {
			
			B[j] = A[i];
		}
		
		for(int y:A) {
			System.out.print(y + ",");
		}
		
		System.out.println();
		for(int x:B) {
			System.out.print(x + ",");
		}
	}

}
