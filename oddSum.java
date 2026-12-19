package Recursion;

public class oddSum {
    static int oddsum(int n){
        if(n==0){
            return 0 ;
        }
        int add=0;
       oddsum(n-1);
        if(n%2!=0){
           add=add+n;
        }
        return add;
    }
    public static void main(String[] args) {
        oddsum(10);
    }
}
