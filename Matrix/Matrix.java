package Matrix;

import java.util.Scanner;

public class Matrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // First way to define matrix
       // int [][] arr=new int[2][3];
        // Second way to define matrix
//        int [][] arr= {{1,2,3},{6,2,7}};
//        // Printing Array
//        for(int i =0; i< arr.length; i++){
//            for(int j=0; j<arr[0].length; j++){
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
        System.out.print("Enter Number of Row:");
        int row=sc.nextInt();
        System.out.print("Enter Number of Column:");
        int column=sc.nextInt();
        int [][]arr3=new int[row][column];
        // Input in  array
        System.out.println("Enter Elements:");
        for(int i=0; i<row; i++){
            for(int j=0; j<column; j++){
               arr3[i][j]=sc.nextInt();
            }
        }
        int  sum=0;
        // Printing
        for(int i=0; i<arr3.length; i++){
            for(int j=0; j<arr3[0].length; j++){
                System.out.print(arr3[i][j]+" ");
                sum+=arr3[i][j];

            }
            System.out.println();
        }
//        System.out.println(sum);

    }
}
