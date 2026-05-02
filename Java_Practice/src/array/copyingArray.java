package array;

public class copyingArray {
	
	public static void main(String[] args) {
		
		int A[]= {3,4,5,66,7,53,2,12,54,23};
		System.out.println("length : " + A.length);
		
		int B[] = new int[10];
		
		for(int i =0; i<A.length;i++) {
			B[i]=A[i];
		}
		
		for(int x:B) {
			System.out.print(x + ",");
		}
	}

}
