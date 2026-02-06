package number_problem;

public class p6 {

	public static void main(String[] args) {
		int n = 789, rev = 0;
		while(n > 0){
		    rev = rev * 10 + (n % 10);
		    n /= 10;
		}
		System.out.println(rev);


	}

}
