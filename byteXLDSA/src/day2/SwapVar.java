package day2;

public class SwapVar {
	// there is no space complexity
	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		System.out.println("Before swap a is "+ a);
		System.out.println("Before swap b is "+ b);
		a = a+b; // 30
		b = a-b; // 30 -20 = 10
		a = a-b; // 30 -10 = 20
		System.out.println("____________");
		System.out.println("After swap a is "+ a);
		System.out.println("After swap b is "+ b);
		

	}

}
