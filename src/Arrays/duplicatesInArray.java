package Arrays;

public class duplicatesInArray {

	public static void main(String[] args) {
		
		int a[] = {1,2,34,23,2,23,1,5,7,3};
		findDuplicates(a);
	}
		
		public static void findDuplicates(int a[]) {
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]==a[j]) {
					System.out.println("Duplicates are: "+a[i]);
				}
			}
		}

	}
	}


