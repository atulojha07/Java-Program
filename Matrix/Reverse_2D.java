package Matrix;

import java.util.Scanner;

public class Reverse_2D {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int arr[][]=new int [3][4];
        // Take Input
        System.out.println("Enter the Elements:");
        for (int i=0; i< arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }
        /// Print Matrix
        for(int i=0; i< arr.length; i++){
            for (int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        // Print in Reverse
        System.out.println("Again");
        for (int i=0; i< arr.length; i++){
            for (int j= arr[i].length-1;j>=0; j--){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
