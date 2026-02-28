package day4;

public class PrimeApproach2 {

	public static void main(String[] args) {
		int n=40;
		boolean [] prime = new boolean[n+1]; // false;
		sieve(n,prime);

	}
	static void sieve(int num,boolean[] prime) {
		for(int i=2;i*i<=num;i++) {
			if(!prime[i]) {
				for(int j=i*2;j<=num;j=j+i) {
					prime[j] = true;
				}
			}
		}
		for(int k=2;k<num;k++) {
			if(!prime[k]) {
				System.out.print(k + " ");
			}
		}
	}

}
