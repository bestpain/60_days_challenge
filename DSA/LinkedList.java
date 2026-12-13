class Node{
    int value;
    Node next;

    public Node(int value){
        this.value = value;
        next = null;
    }

    @Override
    public String toString() {
        return "Node{" +
                "value=" + value +
                ", next=" + next +
                '}';
    }
}


public class LinkedList {
    public static void main(String[] args) {
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        Node five = new Node(5);

        one.next = two;
        two.next = three;
        three.next = four;
        four.next = five;
        five.next = null;

//        printLinkedList(one);
        reverseLinkedList(one);
        printLinkedList(one);

    }

    public static void printLinkedList(Node root){
        while(root != null){
            System.out.println(root);
            root = root.next;
        }
    }

    public static void reverseLinkedList(Node root){
        Node curr = root;
        Node prev = null;
        Node next = null;

        while(curr.next != null){
            prev = curr.next; // 2
            next = prev.next; //3

            prev.next = curr;
            curr.next = prev;

            curr = prev;
        }
//        root.next = null;
    }
}
