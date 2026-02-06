package looping_statement;

import java.util.Scanner;

public class p6 {
    public static int factorial(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        return f;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();   
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            int num = sc.nextInt();
            sum += factorial(num);
        }

        System.out.println(sum);
        sc.close();
    }
}

