package day2;

public class PrimuNums {
	public static void main(String[] args) {

		for(int i=2;i<51;i++) {
			boolean isPrime = true;
			for(int p=2;p<i;p++) {
				if(i%p==0) {
					isPrime = false;
				}
			}
			if(isPrime) {
				System.out.print(i + " ");
			}
		}
	}

}
