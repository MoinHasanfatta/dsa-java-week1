package day2;

public class EvenOdd {

	public static void main(String[] args) {
		int max = 10;
		System.out.print("Even nums : ");
		for(int i=0;i<=max;i++) {
			if(i%2 ==0) {
				System.out.print(i+ " ");		

			} 
		}
		System.out.print("\nOdd nums : ");
		for(int i=0;i<max;i++) {
			if(i%2!=0) {
				System.out.print(i + " ");
			}
		} 

	}

}
