public class BubbleSort {
    public static void main(String[] args) {
        int[] array = {13 ,46 ,24 ,52 ,20 ,9};
        int temp;
        for (int i = 0; i < array.length -1; i++) { // or you can use ( i<= array.length - 2)
            for (int j = 0; j < array.length- 1 - i ; j++) {
                if(array[j] > array[j+1]){
                    temp = array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }
            }


            for (int k = 0; k < array.length; k++) {
                System.out.print(array[k]+" ");
            }
            System.out.println("");
        }
    }
}
