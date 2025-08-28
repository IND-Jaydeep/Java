public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {1,4,7,9,13,17,21,45,94};
        // binary search is only applicable on sorted array
        binarySearch(arr,13 , 0 , arr.length -1);// this will print the index of element
    }
    public static void binarySearch(int[] arr , int num , int low , int high){
        int mid = (high - low)/2;
        if(arr[mid] == num){
            System.out.println(num+"is at "+mid+"index");
            return;
        }
        if (arr[mid]>num){
        }

    }
}
