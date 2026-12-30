package LeedCode;

public class Q_238_Re {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int sum1=0;
        for (int i=0; i<n; i++){
            sum1+=nums[i];
        }
        int sum=(n*(n+1))/2;

        int result=sum-sum1;
        return result;
    }
    public static void main(String[] args) {
        int nums[]={1, 2, 3, 5};
        int nums1[]={9,6,4,2,3,5,7,0,1};
        Q_238_Re Q1=new Q_238_Re();
        System.out.println(Q1.missingNumber(nums1));

    }
}
