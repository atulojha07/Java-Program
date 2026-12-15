package Matrix;
import java.util.Scanner;

public class ColumnWisePrinting {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[][]=new int[3][3];
        for (int i=0; i<arr.length; i++){
            for (int j=0; j<arr[0].length; j++){
                arr[i][j]=sc.nextInt();
            }
        }

        //ColumnWisePrinting
        for(int j=0; j<arr.length; j++){
            for (int i=0; i< arr[0].length;i++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
