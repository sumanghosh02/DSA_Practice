package Array;

public class ArrayAsArgu {

    public static void update(int arr[], int nonChangable){
        for(int i=0; i<arr.length; i++){
            arr[i] += + 1;
        }
        nonChangable = 10;
    }

    public static void main(String[] args) {
        int marks[] = {98,95,99};
        int nonChangable = 5;
        update(marks,nonChangable);
        System.out.println("Follow Pass by Value: "+nonChangable);  // array follows pass by ref. // variable follows pass by value.

        System.out.println();

        for (int i=0; i<marks.length; i++){

            System.out.print("follows pass by ref. " + marks[i] + " ");
            System.out.println();
        }

    }

}
