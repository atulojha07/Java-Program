package Recursion;

public class PrintThePower {
    static int reverse(int n)
    {
        int num=0;
        while (n>0){
            num=(num*10)+(n%10);
            n=n/10;
        }
        return num;
    }
    static int power(int n){
        if(n==0){
            return 1;
        }
        return n*reverse(n-1);
    }
    public static void main(String[] args) {
        System.out.println(power(10));

    }
}
