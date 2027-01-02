class Node{
    int data;
    Node prev;
    Node next;

    Node(int data){
        this.data=data;
        this.prev=null;
        this.next=null;
    }
}
class DoublyLinkedList{
    Node head;
    Node tail;
    void insertAtBeginning(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
        }
        else{
            newNode.next=head;
            head.prev=newNode;
            head=newNode;
        }
    }
    void insertAtEnd(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
        }
        else{
            tail.next=newNode;
            newNode.prev=tail;
            tail=newNode;
        }
    }
    void forwardDisplay(){
        Node temp=head;
        System.out.println("Forward Display:");
        while(temp!=null){
            System.out.print(temp.data+"<->");
            temp=temp.next;
        }
        System.out.println("NULL");
    }
    void backwardDisplay(){
        Node temp=tail;
        System.out.println("Backward Display:");
        while(temp!=null){
            System.out.print(temp.data + "<->");
            temp=temp.prev;
        }
        System.out.println("NULL");
    }
    void search(int key){
        Node temp=head;
        int position=1;
        boolean found=false;
        while(temp!=null){
            if(temp.data==key){
                System.out.println(key+"Found at position"+position);
                found=true;
                break;
            }
            temp=temp.next;
            position++;
        }
        if(!found){
            System.out.println(key+"Not found");
        }
    }

    public static void main(String[]args){
        DoublyLinkedList list=new DoublyLinkedList();
        list.insertAtBeginning(20);
        list.insertAtBeginning(10);
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        System.out.println("Forward Traversal:");
        list.forwardDisplay();
        System.out.println();
        list.backwardDisplay();
        System.out.println();
        System.out.println("Searching:");
        list.search(30);
        list.search(50);
    }
}