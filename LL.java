import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter no of nodes :");
        int n = sc.nextInt();
        ListNode curr = new ListNode(0);
        ListNode temp = curr;
        for(int i =0 ; i<n ;i++)
        {
            System.out.println("Enter data at node :" + (i+1));
            int d = sc.nextInt();
            ListNode dummy = new ListNode(d);
            temp.next = dummy;
            temp = temp.next;
        }
        temp = curr.next;
        while(temp!=null)
        {
            System.out.println(" nodes are :" + temp.val);
            temp = temp.next;
        }
        sc.close();
    }
    public static class ListNode
    {
        int val ;
        ListNode next;
        ListNode(int val)
        {
            this.val = val;
            this.next = null;
        }
    }
}