package in.pavan.java;

import java.util.Iterator;

public class FibanocciEx {
	
	public static void main(String[] args) {
		
		int n1=0; int n2 =1;
		int x = 10;
		
		for(int i=0; i<x;i++) {
			System.out.print(n1 + " ");
			
			int n3 = n2 + n1;
			n1 = n2;
			n2 = n3;
		}
	}

}
