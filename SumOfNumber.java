package Recursion;

public class SumOfNumber {
    static void  sumOfNumber(int n){
        if(n<=0){
            return;
        }
        System.out.print(n+" ");
        sumOfNumber(n-5);
        int n2=n;
        while (n2>=0){
            System.out.print(n);
            sumOfNumber(n+5);
        }
    }
    public static void main(String[] args) {
        sumOfNumber(16);
    }
}
