import java.util.*;

public class Multiple2Number {

    public static int calculate(int a, int b) {
        int mull = a * b;
        return mull;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("enter second number: ");
        int b = sc.nextInt();

        int mull = calculate(a, b);
        System.out.print("your multiple is: ");
        System.out.println(mull);

    };

}

//input = 2,4;

//output = 8;