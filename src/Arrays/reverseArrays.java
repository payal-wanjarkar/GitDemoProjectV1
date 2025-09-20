package Arrays;

import java.util.Arrays;

public class reverseArrays {

	public static void main(String[] args) {
		int a[] = {1,2,3,4,5,6};
		
		System.out.println("Original array: "+Arrays.toString(a));
		
		revereseArray(a);
		
		System.out.println("Revered array: "+Arrays.toString(a));
       
	}
	
	public static void revereseArray(int[] a) {
		
				int start = 0;
				int end = a.length-1;
				
				while(start<end) {
				int temp = a[start];
				a[start]=a[end];
				a[end]=temp;
				
				start++;
				end--;
				}		
	}

}
