package day3;

public class Sum1000 {

	public static void main(String[] args) {
		
		System.out.println(addUp(1000));
	}
	
	static int addUp(int num) {
		int sum=0;
		for(int i=0;i<=num;i++) {
			sum+=i;
		}
		return sum;
	}

}
// O(n) // input == 1000 so 1000 steps
// computer is taking 1000 steps to find the answer
// 1 + 2+ 3+ 4+ 5...+999+1000 == 500500