package number_problem;

public class p10 {
	public static void main(String[] args) {
	int n = 153, temp = n, sum = 0;

	while(temp > 0){
	    int d = temp % 10;
	    sum += d * d * d;
	    temp /= 10;
	}

	if(sum == n)
	    System.out.println("Armstrong");
	else
	    System.out.println("Not Armstrong");

}
}
