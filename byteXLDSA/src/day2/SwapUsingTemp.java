package day2;

public class SwapUsingTemp {
	// Basic space complexity
	public static void main(String[] args) {
		int a=10;
		int b=20;
		int temp;
		System.out.println("Before Swap a is "+ a);
		System.out.println("Before Swap b is "+ b);
		temp=a;
		a=b;
		b=temp;
		System.out.println("After logic a is "+ a);
		System.out.println("After logic b is "+ b);
		

	}

}
