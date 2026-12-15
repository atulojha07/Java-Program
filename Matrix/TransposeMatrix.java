package Matrix;

public class TransposeMatrix {
    static void print(int arr[][]){
        for (int[] row : arr) {
            for (int elem : row) {
                System.out.print(elem + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int arr[][]={{2,3,4,1},{7,8,9,6},{5,6,2,3}};
        for(int i=0; i<arr.length;i++){
            for (int j=i+1; j< arr[0].length; j++){
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
        print(arr);
    }
}
