package Stack;

public class Implement_Stack {
     static class Node {
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
     static  class Stack{
        static  Node head=null;

        public static boolean isEmpty(){
            return head==null;
        }
         // Push
         public static void Push(int data){
             Node newNode=new Node(data);
//             if(isEmpty()){
//                 return -1;
//             }
             newNode.next=head;
             head=newNode;

         }
         //POP
         public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int top=head.data;
            head=head.next;
            return top;
         }

         public static int peek(){
            if(isEmpty()){
                return -1;
            }
            return head.data;
         }

    }

    public static void main(String[] args) {
        Stack s1=new Stack();
        s1.Push(52);
        s1.Push(53);
        s1.Push(54);
        s1.Push(55);
        s1.Push(56);
        System.out.println(s1.peek());
        while (!s1.isEmpty()){
            System.out.print(s1.peek()+" ");
            s1.pop();
        }
    }
}
