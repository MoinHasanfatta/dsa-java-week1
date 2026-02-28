package day4;

public class PrimeApproach1 {

	public static void main(String[] args) {
		System.out.println("Prime numbers between 2 - 40 are : ");
		for(int i=2;i<=40;i++) {
			boolean isPrime = true;
			for(int j=2;j<i;j++) {
				if(i%j ==0) {
					isPrime = false;
					break;
				}
			}
			if(isPrime) {
				System.out.print(i + " ");
			}
		}
	}
// n numbers == 40
// x n checks n
// O of N square
// Worst
}
