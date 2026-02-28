package day3;

public class Fast1000 {

	public static void main(String[] args) {
		System.out.println(addMe(1000));

	}
	
	static int addMe(int n) {
		int sum = n*(n + 1)/2;
		return sum;
	}
// O(1)  Best Case == Takes only 3 steps
}
