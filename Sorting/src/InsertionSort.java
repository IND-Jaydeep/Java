public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {13,46,24,52,20,9};
        int temp;
        int j;

        for (int i = 1; i < arr.length  ; i++ ) {
            j=i;
            while((j>0)&&(arr[j] < arr[j-1]) ){

                temp=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;

                j--;
            }
            for(int k = 0; k < arr.length; k++) {
                System.out.print(arr[k]+" ");
            }
            System.out.println(" ");

        }
    }
}
