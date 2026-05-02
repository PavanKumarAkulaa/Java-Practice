package array;

public class insertElement {

	public static void main(String[] args) {

		int[] arr = new int[9];//2,32,34,76,14,0,0,0,0
		arr[0] = 2;
		arr[1] = 32;
		arr[2] = 34;
		arr[3] = 76; 
		arr[4] = 14;

		int insert_index = 3;
		int assigning_value = 20;

		System.out.println("Array length = "+arr.length);
		
		for(int i= arr.length-1;i>insert_index;i--) {
		  arr[i] = arr[i-1]; //
		}
		
		arr[insert_index] = assigning_value;

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}

	}

}
