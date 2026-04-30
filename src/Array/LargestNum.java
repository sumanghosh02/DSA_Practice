package Array;

public class LargestNum {
    public static int largestNum(int arr[]){
        int largest = arr[0];
        for(int i=0; i<arr.length; i++){
            if(largest < arr[i]){ // sign is less than
                 largest = arr[i];
            }
        }
            return largest;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,6,3,5,7};
        int result = largestNum(arr);
        System.out.println(result);
    }
}
