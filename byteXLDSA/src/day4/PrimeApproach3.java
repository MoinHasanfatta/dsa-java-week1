package day4;

public class PrimeApproach3 {

	public static void main(String[] args) {
		int n = 40;
		for(int i=2;i<=n;i++) {
			System.out.println(i + " - "+ prime(i));
		}

	}
	static boolean prime(int num) {
		// 40 == 6.67
		int c=2;
		while(c*c<=num) {
			if(num%c==0) {
				return false;
			}
			c++;
		}
		return true;
	}
	
// Divisible of 40
	// 40 = 1 X 40
	// 40 = 2 X 20
	// 40 = 4 X 10
	// 40 = 5 X 8
	// O(n log n)
}
