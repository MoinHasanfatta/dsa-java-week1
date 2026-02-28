package day5;

public class RevArray {

	public static void main(String[] args) {
		int [] arr = {6,4,3,1,8}; // {8,1,3,4,6}
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i] + " ");
		}

	}

}
