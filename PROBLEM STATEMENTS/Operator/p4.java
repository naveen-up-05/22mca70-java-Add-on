package Operator;

public class p4 {
	public static void main(String[] args) {

        int a = 5;
        int b = 10;

        System.out.println("Before Swapping:");
        System.out.println("a = " + a + ", b = " + b);

        
        int temp = a;
        a = b;
        b = temp;

        System.out.println("After Swapping:");
        System.out.println("a = " + a + ", b = " + b);
    }

}
