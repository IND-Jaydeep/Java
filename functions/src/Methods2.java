import java.util.Scanner;

public class Methods2 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter the value of a");
            int a = sc.nextInt();
            System.out.println("enter the value of b");
            int b = sc.nextInt();
            int answer = addition(a , b); // here value returend by a function is stored in answer variable
            System.out.println("addtion is "+ answer);
        }
        public static int addition(int a ,int b){
            return a+b;
        }

}
