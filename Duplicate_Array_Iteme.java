package GFG_Soleve_Problem;

import java.util.*;

public class Duplicate_Array_Iteme {
    static List<Integer> duplicate(int arr[]){
        Arrays.sort(arr);
        List<Integer>ls=new ArrayList<>();
        for(int i=0; i< arr.length-1; i++){
            if(arr[i]==arr[i+1]){
                ls.add(arr[i]);
            }
        }
        Collections.sort(ls);
        return ls;
    }
    public static void main(String[] args) {
        int arr[]={2, 3, 1, 2, 3};
        int arr2[]={0, 3, 1, 2};
        int arr3[]={2};
        System.out.print(duplicate(arr));
    }
}
