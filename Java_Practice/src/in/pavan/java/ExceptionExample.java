package in.pavan.java;

class SmallAgeException extends RuntimeException{
	SmallAgeException() {
		// TODO Auto-generated constructor stub
	}
	
	SmallAgeException(String str){
		super(str);
	}
}

class BigAgeException extends RuntimeException{
	BigAgeException() {
		// TODO Auto-generated constructor stub
	}
	
	BigAgeException(String str){
		super(str);
	}
}


public class ExceptionExample {
	
	public static void main(String[] args) {
		//int age = Integer.parseInt(args[0]);
		int age = 18;
		try {
			if(age < 20) {
				throw new SmallAgeException("Your age is less than 20");
			}
			else if(age > 30) {
				throw new BigAgeException("Your age is more than 30");
			}
			else {
				System.out.println("you are eligible");
			}
		} 
		catch (SmallAgeException se) {
			se.printStackTrace();
		}
		catch (BigAgeException be) {
			be.printStackTrace();
		}
		System.out.println("last one");
	}

}
