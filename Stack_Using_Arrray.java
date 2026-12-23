package Stack;

public class Stack_Using_Arrray {
    public static class Stack{
        private int arr[]=new int[5];
        private   int idx=0;
        void push(int data){
            arr[idx]=data;
            idx++;
        }
        int peek(){
            if(idx==0){
                System.out.println("Khali");
                return-1;
            }
            return arr[idx-1];
        }
        int pop(){
            if(idx==0){
                System.out.println("Khali");
                return-1;
            }
            int top=arr[idx-1];
            arr[idx-1]=0;
            idx--;
            return top;
        }
        void display(){
            for (int i=0; i<=idx-1; i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Stack s1=new Stack();
        s1.push(4);
        s1.push(5);
        s1.push(6);
        s1.display();
        s1.pop();
        s1.display();
    }
}
