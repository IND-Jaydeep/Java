import java.util.Scanner;
public class Array1 {
    public static void main(String[] args) {
        int[] arr = new int[5];
        // after declaration all the values are 0 of array indexes
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
        // printing a array
        System.out.println("array is");
        for (int i = 0; i < 5; i++) {
            System.out.print(arr[i]+" ");
        }
        // we can also declare and also intialize the array at same time by doing
        int[] arr2 ={ 1, 2, 3};
        // this only work at the time of declaration at the time of changing or modifying the elements this will not work
    }
}
