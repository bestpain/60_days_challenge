import java.util.List;

//Merge Two Sorted Linked Lists
public class LinkedListV2 {
    public static void main(String[] args) {
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        Node five = new Node(5);
        Node six = new Node(6);

        Node firstLL = generateLinkedList(List.of(one, three, five));
        Node secondLL = generateLinkedList(List.of(two, four, six));

//        System.out.println(firstLL);
//        System.out.println(secondLL);

        System.out.println(mergeTwoSortedArray(firstLL, secondLL));

    }

    public static Node generateLinkedList(List<Node> nodes) {
        Node firstNode = nodes.getFirst();
        Node tempNode = firstNode;

        for (int i = 1; i < nodes.size(); i++) {
            tempNode.next = nodes.get(i);
            tempNode = tempNode.next;
        }

        return firstNode;
    }

    public static Node mergeTwoSortedArray(Node a, Node b) {
        //1,3,5 // 2,4,6
        Node dummy = new Node(0);
        Node current = dummy;

        while (a != null && b != null) {
            if (a.value < b.value) {
                current.next = new Node(a.value);
                a = a.next;
            } else {
                current.next = new Node(b.value);
                b = b.next;
            }
            current =current.next;
        }
        current.next = a == null ? b : a;

        return dummy.next;
    }
}
