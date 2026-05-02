package in.pavan.java;

public class MultiArrayExample {
	
	public static void main(String[] args) {
		
		int arr[][] = {{1,4,5,7},{3,6,9,4},{9,3,6,5}};
		//arr[][] = {{1,4,5,7},{3,6,9,4},{9,3,6,5}};
		System.out.println("Length :"+arr[0].length);
		System.out.println(arr[1][2]);
		
		System.out.println("=====");
		for(int i = 0; i<3; i++) {
			for(int j=0; j<4; j++) {
				System.out.print(arr[i][j] + " ");
			}
				
		}		
			
					
		/*
		 * for (int[] is : arr) {
		 * for (int av : is) {
		 * System.out.println(av);
		 * }
		 * }
		 */
	}

}
