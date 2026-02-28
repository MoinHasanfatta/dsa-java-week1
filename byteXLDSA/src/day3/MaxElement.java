package day3;

public class MaxElement {

	public static void main(String[] args) {
		int max=0;
		int [] arr = {45,56,78,90,33,21};
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];

			}
		}
		System.out.println(max);
	}
}




