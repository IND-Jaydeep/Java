import java.util.Scanner;
public class Linear {
    public static void main(String[] args) {
        int[] arr = {14,34,53,22,66,19};
        Scanner sc = new Scanner(System.in);
        System.out.println("Emter the number you want to search");
        int number = sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if(number == arr[i]){
                System.out.println("number found on "+i+"th index");
            }
        }
    }
}
