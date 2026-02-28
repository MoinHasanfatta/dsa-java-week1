package day3;

public class ArmStrong {

	public static void main(String[] args) {
		int num = 378;
		if(isArmstrong(num)) {
			System.out.println(num + " is Armstrong");
		}else {
			System.out.println(num + " is not Armstrong");
		}

	}
	
	public static boolean isArmstrong(int n) {
		int original = n;
		int sum = 0;
		while(n !=0) {
			int digit = n%10;
			sum += digit * digit * digit;
			n/=10;
		}
		return sum == original;
	}

}
