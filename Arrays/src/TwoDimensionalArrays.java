import java.util.Scanner;
public class TwoDimensionalArrays {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows");
        int row = sc.nextInt();
        System.out.println("enter the number of columns");
        int col = sc.nextInt();

        // this is how we intialize the 2d array
        int[][] matrix = new int[row][col];
        // as intiaized all the elements of array are 0

        // using a for loop to take input in array
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.println("enter the elenemt for position ["+i+"]["+j+"]");
                matrix[i][j] = sc.nextInt();
            }
        }
        // printing the 2d array
        System.out.println("Your inputed 2d array is");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println("");
        }
    }
}
