package day5;

public class SearchSortDemo {

	// Linear Search
	static int linearSearch(int [] arr, int key) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i] == key)
				return i;
		}
		return -1;
	}
	// Insertion Sort for Sorting Array
	static void insertionSort(int[] arr) {
		for(int i=1;i<arr.length;i++) {
			int key = arr[i];
			int j = i-1;
			while(j>=0 && arr[j] > key) {
				arr[j+1] = arr[j];
				j--;
			}
			arr[j+1] = key; // Sorting the data
		}
	}
	// Binary Search
	static int binarySearch(int[] arr,int key) {
		int low = 0;
		int high = arr.length -1;
		while (low <= high) {
			int mid = (low + high)/2;
			if(arr[mid] == key)
				return mid;
			else if(key < arr[mid])
				high = mid - 1;
			else low = mid + 1;

		}
		return -1;
	}

	public static void main(String[] args) {
		int arr[] = {5,2,9,1,3};
		System.out.println("Original array : ");
		for(int i : arr) {
			System.out.print(i + " ");
		}
		System.out.println(" ");
		// Linear
		System.out.println("Linear Search (find 2) : " + linearSearch(arr,2));

		// Sorting for Binary Search
		insertionSort(arr);

		// Binary Search
		System.out.println("Binary Search (find 5) : "+ binarySearch(arr,5));

		// Print Sorted Array
		System.out.println("Sorted Array : ");
		for(int i : arr) {
			System.out.print(i + " ");
		}


	}

}
