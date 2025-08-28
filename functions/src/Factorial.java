import java.util.Scanner;
public class Factorial {
    // lets try to find factorial with the help of function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number= sc.nextInt();
        int answer= factorial(number);
        System.out.println("the factorial of number is "+answer);
    }
    public static int factorial(int n){
        int fact = 1 ;
        for (int i = 1; i <= n ; i++) {
            fact = fact * i;
        }
        return fact;
    }

}
