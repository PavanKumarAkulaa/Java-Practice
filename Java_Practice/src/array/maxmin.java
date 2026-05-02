package array;

public class maxmin {
	
	public static void main(String[] args) {
		
		int arr[] = {2,5,44,33,2,21,78};
		
		int max = arr[0];
		
		for(int i =1; i<arr.length; i++) {
			
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		
		System.out.println("max arr is ::" + max);
	}

}
