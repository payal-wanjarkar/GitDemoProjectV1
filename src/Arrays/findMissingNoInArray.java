package Arrays;

public class findMissingNoInArray {

	public static void main(String[] args) {

		
		int a[] = {1,3,5,4,7,6,9,0,8};
		
		int missingNumber = findMissingNumber(a);
		System.out.println("Missing number in array is: "+missingNumber);
	}

	public static int findMissingNumber(int a[]) {
		
		int n = a.length;
		int expectedSum = (n*(n+1))/2;
		int actualSum=0;
		
		for (int i : a) {
			actualSum+=i;
		}
		return  expectedSum - actualSum;
	}
}
