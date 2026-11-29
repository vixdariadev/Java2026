import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // 1. Example 1, 2, 3 через власний клас ListNode
        ListNode l1_ex1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode l2_ex1 = new ListNode(1, new ListNode(3, new ListNode(4)));
        System.out.print("Example 1 (ListNode): ");
        printList(solution.mergeTwoLists(l1_ex1, l2_ex1));

        System.out.print("Example 2 (ListNode): ");
        printList(solution.mergeTwoLists(null, null));

        ListNode l2_ex3 = new ListNode(0);
        System.out.print("Example 3 (ListNode): ");
        printList(solution.mergeTwoLists(null, l2_ex3));

        // 2. Виконання через стандартний LinkedList та Collections
        System.out.println("\n--- Через java.util.LinkedList та Collections ---");

        LinkedList<Integer> list1 = new LinkedList<>(Arrays.asList(1, 2, 4));
        LinkedList<Integer> list2 = new LinkedList<>(Arrays.asList(1, 3, 4));
        System.out.println("Example 1 (LinkedList): " + mergeWithCollections(list1, list2));

        System.out.println("Example 2 (LinkedList): " + mergeWithCollections(new LinkedList<>(), new LinkedList<>()));

        System.out.println("Example 3 (LinkedList): " + mergeWithCollections(new LinkedList<>(), new LinkedList<>(Collections.singletonList(0))));
    }

    public static LinkedList<Integer> mergeWithCollections(LinkedList<Integer> l1, LinkedList<Integer> l2) {
        LinkedList<Integer> result = new LinkedList<>(l1);
        result.addAll(l2);
        Collections.sort(result);
        return result;
    }

    public static void printList(ListNode head) {
        System.out.print("[");
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) {
                System.out.print(", ");
            }
            head = head.next;
        }
        System.out.println("]");
    }
}
