package practices;

import java.util.Arrays;

public class StringEx1 {
	
	public static void main(String[] args) {
        int array[] = {22,12,33,1,55};
        System.out.println(array.length);
        int max =array[0];
        int min =array[0];
        
        for(int i = 1; i < array.length; i++) {
        	if(array[i] > max ) {
        		max = array[i];
        	}
        	
        	if(array[i] < min ) {
        		min = array[i];
        	}
        }
        
        System.out.println("max :" + max);
        System.out.println("min : "+ min);
    }

}
