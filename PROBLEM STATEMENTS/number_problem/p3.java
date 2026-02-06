package number_problem;

public class p3 {

	public static void main(String[] args) {
		int n = 234, sum = 0;
		while(n > 0){
		    sum += n % 10;
		    n /= 10;
		}
		System.out.println(sum);


	}

}
