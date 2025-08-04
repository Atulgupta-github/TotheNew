package LinkedList;

import javax.print.event.PrintJobAttributeListener;

public class LinkListImp {

	public static void main(String[] args) {
		Node curr = new Node(10);
		curr.next= new Node(20);
		curr.next.next= new Node(30);
		
		printlist(curr);
		
		Node y = insertFirst(curr, 5);
		
		printlist(y);
		
		Node z = insertLast(y, 40);
		
		printlist(z);
		
		Node a=deleteFirst(z);
		
		printlist(a);
		
		Node b = deleteLast(a);
		
		printlist(b);
		
		
		midValue(b);
		
		
		
		

	}
	
	
	public static  void printlist(Node head) {
		Node curr = head;
		while(curr!= null) {
			System.out.println(curr.data);
			curr= curr.next;
		}
	}
	
	public  static Node insertFirst(Node head, int x) {
		Node temp = new Node(x);
		temp.next= head;
		return temp;
		
	}
	
	public static Node insertLast(Node head, int x) {
		Node temp = new Node(x);
		Node curr =head;
		while(curr.next!= null) {
			curr= curr.next;
		}
		curr.next=temp;
		return head;
	}
	
	public  static Node deleteFirst(Node head) {
		return head.next;
	}
	
	public  static Node deleteLast(Node head) {
		Node curr= head;
		while(curr.next.next!= null) {
			curr= curr.next;
		}
		curr.next=null;
		return head;
	}
	
	
	public static void midValue(Node head) {
		Node slow=head;
		Node fast=head;
		while(fast!=null && fast.next!= null) {
			slow= slow.next;
			fast= fast.next.next;
		}
		System.out.println(slow.data);
	}

}
class Node{
	int data;
	Node next;
	Node(int x){
		data=x;
		next = null;
	}
	
}