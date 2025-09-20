package Arrays;

public class findminMaxInArray {

	public static void main(String[] args) {
		
		
		int a[] = {1,2,45,345,-1334,0};
		
		int min = a[0];
		int max = a[0];
		
		for(int i=1;i<a.length;i++) {
			if(a[i]<min) {
				min=a[i];
			}else if(a[i]>max) {
				max=a[i];
			}
		}
		System.out.println("Min: "+min);
		System.out.println("Max: "+max);
	}

}
