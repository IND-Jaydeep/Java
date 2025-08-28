public class SelectionSort {
    public static void main(String[] args) {
        int[] array = {13 , 46, 24 , 52 , 20 , 9 };
        //
        // in selection sort we search for a smallest element in unsorted array and replace it with first element of
        // unsorted array
        //
        int min , temp;
        int min_index;
        for (int i = 0; i < array.length -1 ; i++) {
            min = array[i];
            min_index = array[i];
            for (int j = i; j < array.length; j++) {
                if(min > array[j]){
                    min = array[j];
                    min_index = j;
                }
            }
            temp =array[i];
            array[i]=array[min_index];
            array[min_index]=temp;
            for (int k = 0; k < array.length; k++) {
                System.out.print(array[k]+" ");
            }
            System.out.println("");

        }

    }
}
