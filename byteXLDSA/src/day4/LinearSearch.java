package day4;

public class LinearSearch {
	
	public static int linear(int [] arr, int target) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i] == target) {
				return i; // return the index of target
			}
		}
		return -1; // If target not found return - 1
	}

	public static void main(String[] args) {
		int arr[] = {10,23,45,70,11,15}; //  index == 1
		int target = 23;
		int result = linear(arr,target);
			if(result == -1) {
				System.out.println("Element not Found");
			} else {
				System.out.println("Element found at index : "+ result);
			}
	}

}
