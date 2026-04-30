package Array;

public class SmallestNum {

    public static int smallestNo(int arr[]){

        int smallestNum = arr[0];

        for(int i=1; i<arr.length; i++){
            if(smallestNum > arr[i]){
                smallestNum = arr[i];

            }
        }
        return smallestNum;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,6,3,5,0};
        int result = smallestNo(arr);
        System.out.println(result);
    }
}
