public class MergeSortCode {

    public static void main(String[] args) {
        int[] arr = {3,1,2,4,1,5,2,6,4};
        int high = arr.length-1; // high is should be 8 because it should point towards last element and
        //
        mergeSort(arr,0,high);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }


    public static void mergeSort(int[] arr ,  int low , int high){
        if(low >= high) return;
        int mid = (low + high)/2 ;
        mergeSort (arr,low,mid);
        mergeSort (arr,mid+1,high);
        merge(arr,low ,mid ,high);
    }

    public static void merge (int[] arr , int low , int mid , int high){
        int[] temp = new int[ high- low +1];
        int left = low;
        int right = mid +1 ;
        int tempsIndex = 0;
        // this is the first while loop
        while(left<= mid && right <= high){
            if (arr[left]<=arr[right]) {
                // adding element of first array (low to mid) in the temp array
                temp[tempsIndex]=arr[left];
                tempsIndex++;
                left++;
            } else{
                temp[tempsIndex]=arr[right];
                tempsIndex++;
                right++;
            }
        }
        // one of the condition of above while loop will be false because one of the array is exhausted

        // if right  array is exhausted then we need to take elements from left array
        while(left<= mid){
            temp[tempsIndex]=arr[left];
            tempsIndex++;
            left++;
        }

        // if left array is exhausted the  then we need all remaining elements of right in temp array
        while(right<=high){
            temp[tempsIndex]=arr[right];
            tempsIndex++;
            right++;
        }

        // till now , we have created a temp now we have to map all the elements of temp inside the original array arr
        // for this we will use for loop
        for (int i = 0 ,j = low; i < temp.length; i++,j++) {
            arr[j]=temp[i];
        }
    }
}

