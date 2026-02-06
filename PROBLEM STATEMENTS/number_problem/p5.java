package number_problem;

public class p5 {

	public static void main(String[] args) {
		int n = 145, temp = n, sum = 0;

		while(temp > 0){
		    int d = temp % 10;
		    int fact = 1;
		    for(int i=1;i<=d;i++){
		        fact *= i;
		    }
		    sum += fact;
		    temp /= 10;
		}
		System.out.println(sum);


	}

}
