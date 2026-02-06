package number_problem;

public class p4 {

	public static void main(String[] args) {
		int n = 123, product = 1;
		while(n > 0){
		    product *= n % 10;
		    n /= 10;
		}
		System.out.println(product);


	}

}
