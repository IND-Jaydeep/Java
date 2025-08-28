import java.util.Scanner;
public class Mehtods1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of a");
        int a = sc.nextInt();
        System.out.println("enter the value of b");
        int b = sc.nextInt();
        addtion(a , b);
    }
    public static void addtion(int a , int b){
        System.out.println("addtion of a "+ a +" and " + b + " is "+ (a+b));
    }


}
