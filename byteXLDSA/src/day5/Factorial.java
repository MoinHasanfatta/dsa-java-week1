package day5;

public class Factorial {

	public static void main(String[] args) {
		// find the factorial of num 5
		System.out.println(fact(5));

	}
	static int fact(int n) {
		if(n <=1)
			return 1; // base case
		return n * fact(n-1); // recursive call
	}

}
