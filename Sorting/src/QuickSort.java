public class QuickSort {
    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 1 ,1, 7, 9, 5, 6};
        quicksort(arr,0 ,arr.length - 1);
        for (int i = 0; i < arr.length ; i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static void quicksort(int[] arr ,int low , int high){
        if(low>= high) return;
        int partition_index= partition( arr , low , high);
        quicksort(arr,low,partition_index-1);
        quicksort(arr ,partition_index+1 ,high);
    }
    public static  int partition(int[] arr ,int low , int high){
        int paritition_index;
        int pivot = arr[low];
        int i = low;
        int j = high;
        int temp;
        while(i<j){
            while(arr[i] <= pivot && i < high){ // we will try to find the element which is larger than the
                i++;                            // pivot so now after this loop i will point at element whihc is larger thant pivot
            }// also here we are doing arr[i] <= pivot becuase we want to skip the elements which are elements that are equal to pivot from
            // selecting

            while(arr[j] > pivot && j > low){  // j will stop when it will find element samller than pivot
                j--;
            }
            if(i<j) { // we are cheching condition here again becuase  i and j are updated on above loops
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            } // this is general swap to make elements at right bigger than pivot and elements are left smaller than  pivot
        }
        if(j < i) {
            temp = arr[low]; // this will happen if i > j means j has crossed i while iterating over array
            arr[low] = arr[j];
            arr[j] = temp;
        } // this is swap to position pivot on its actual location  in sorted array
        return j;

    }

}
