package practices;

public class TcsInterview {

	public static void main(String[] args) {
		
		//i for rows and j for columns      
		//row denotes the number of rows you want to print  
		int i, j, row = 6;       
		//Outer loop work for rows  
		for (i=0; i<row; i++)   {  
		//inner loop work for space      
			for (j=row-i; j>1; j--) {  
				//prints space between  stars  
				System.out.print(" ");   
			}   
			//inner loop for columns  
			for (j=0; j<=i; j++ ) {   
				//prints star      
				System.out.print("* ");   
			}  
			
		//throws the cursor in a new line after printing each line  
		System.out.println();  
		}
		
		
		//write a program to find even/odd without using modulus operator
		
		int inputNumber = 9;
		int quotient = inputNumber/2;
		System.out.println(quotient);
		if(quotient*2 == inputNumber) {
			System.out.println(inputNumber + " is Even number");
		}else {
			System.out.println(inputNumber + " is Odd number");
		}
		
		//approach 2, using bit operator
		if((inputNumber & 1) ==0) {
			System.out.println(inputNumber + " is Even number");
		}else {
			System.out.println(inputNumber + " is Odd number");
		}
	}
	

}
