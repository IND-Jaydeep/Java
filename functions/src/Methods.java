import java.util.Scanner;
public class Methods {

    public static void sayHello(String name){
        System.out.println("hello "+name);
    }
// the functions must be declared inside the class and above the main function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        sayHello(name);
    }
}
