package day5;

public class BinarySearchRecursive {

	public static void main(String[] args) {
		int arr[] = {5,10,15,20,25,35,40,45,80};
		int target = 80; // return the index of target 
		int index = binarySearch(arr,0,arr.length-1,target);
		System.out.println("Found at index : "+ index);
	}
	
	static int binarySearch(int [] arr,int start, int end, int target) {
		if(start > end) 
			return -1;
		int mid = start + (end - start )/2;
		if(arr[mid] == target) 
			return mid;
		else if (arr[mid] < target)
			return binarySearch(arr,mid + 1,end, target);
		else 
			return binarySearch(arr,start,mid - 1,target);
	}
}
