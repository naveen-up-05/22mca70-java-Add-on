package number_problem;

public class p8 {

	public static void main(String[] args) {
		int n = 2375;
		boolean found = false;

		while(n > 0){
		    int d = n % 10;
		    if(d == 2 || d == 3 || d == 5 || d == 7){
		        System.out.print(d + " ");
		        found = true;
		    }
		    n /= 10;
		}
		if(!found)
		    System.out.print("None");


	}

}
