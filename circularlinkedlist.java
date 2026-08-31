class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class circularlinkedlist{
    static Node head = null;
    static void insert(int value){
        Node newNode = new Node(value);
        if (head == null){
            head = newNode;
            newNode.next = head;
            return;
        }
        Node temp = head;
        while(temp.next!=head){
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.next = head;
    }
    static void display(){
        if(head == null){
            return;
        }
        Node temp = head;
        do{
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        while(temp != head);
            System.out.print("(back to head)");
    }
    public static void main(String[]args){
        insert(10);  
        insert(20);
        insert(30);  
        insert(40);
        display();
    }
}
static void delete(int position){
    if(head == null)
        return;
    if(position == 1){
    if(head.next == head){
        head = null;
        return;
    }
    Node temp = head;
    while(temp.next != head){
        temp = temp.next;
        head = head.next;
        temp.next = head;
        return;
    }
    Node temp = head;
    for(int i = 1;i<position-1;i++){
        temp = temp.next;
    }
    temp.next = temp.next.next;
}
} 
