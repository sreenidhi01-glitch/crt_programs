package cse;

public class stack_ll {
	    class Node {
	        int data;
	        Node next;

	        Node(int data) {
	            this.data = data;
	            next = null;
	        }
	    }
	    Node top;
	    public void Stack() {
	        top = null; 
	    }
	    public void push(int value) {
	        Node newNode = new Node(value);
	        newNode.next = top;
	        top = newNode;
	    }
	    public int pop() {
	        if (isEmpty()) {
	            System.out.println("Stack is empty. Cannot pop.");
	            return -1;
	        } else {
	            int value = top.data;
	            top = top.next;
	            return value;
	        }
	    }
	    public int peek() {
	        if (isEmpty()) {
	            System.out.println("Stack is empty. Nothing to peek.");
	            return -1;
	        } else {
	            return top.data;
	        }
	    }
	    public boolean isEmpty() {
	        return top == null;
	    }
	    public void printStack() {
	        if (isEmpty()) {
	            System.out.println("Stack is empty.");
	            return;
	        }
	        System.out.print("Stack (top to bottom): ");
	        Node current = top;
	        while (current != null) {
	            System.out.print(current.data + " ");
	            current = current.next;
	        }
	        System.out.println();
	    }
	    public static void main(String[] args) {
	        stack_ll myStack = new stack_ll();

	        myStack.push(10);
	        myStack.push(20);
	        myStack.push(30);
	        myStack.printStack();

	        System.out.println("Popped: " + myStack.pop());
	        myStack.printStack();
	        System.out.println("Top element: " + myStack.peek());
	    }
	}
