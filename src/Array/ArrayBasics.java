package Array;

import java.util.Scanner;

public class ArrayBasics {

    public static void main(String[] args) {
        //  creation
        //  int[] arr = new int[50];
        //  int[] marks = {1,5,0,3,4,6};

        //  input and output

        int[] marks = new int[50];
        System.out.println("Enter the Values: ");
        Scanner sc = new Scanner(System.in);
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();

        System.out.println("The Element is: "+ marks[0]);
        System.out.println("The Element is: "+ marks[1]);
        System.out.println("The Element is: "+ marks[2]);

        // Array Length

        System.out.println("The Length of Array is: " + marks.length);

    }

}




