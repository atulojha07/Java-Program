package Matrix;
import java.util.Scanner;

public class SnakePrintColumnWise {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[][]=new int[3][3];
        for (int i=0; i<arr.length; i++){
            for (int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }

//        //ColumnWisePrinting
//        for(int j=0; j<arr.length; j++){
//            for (int i=0; i< arr[0].length;i++){
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
        //ColumnWisePrinting
        for(int j=0; j<arr.length; j++){
            if(j%2==0){
                for (int i=0; i< arr[0].length;i++){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
            else {
                for(int i= arr[0].length-1;i>=0; i--){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }

        }
    }
}
