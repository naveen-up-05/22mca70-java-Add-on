package number_problem;

public class p2 {

	public static void main(String[] args) {
		int n = 4567, count = 0;
		while(n > 0){
		    count++;
		    n /= 10;
		}
		System.out.println(count);


	}

}
