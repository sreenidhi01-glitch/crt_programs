package cse;
public class stacks{
	    int maxSize;
	    int[] stackArray;
	    int top;
		public stacks(int size) {
	        maxSize = size;
	        stackArray = new int[maxSize];
	        top = -1; 
	    }
	    public void push(int value) {
	        if (isFull()) {
	            System.out.println("Stack is full. Cannot push " + value);
	        } else {
	            stackArray[++top] = value;
	        }
	    }
	    public int pop() {
	        if (isEmpty()) {
	            System.out.println("Stack is empty. Cannot pop");
	            return -1; 
	        } else {
	            return stackArray[top--];
	        }
	    }
	    public int peek() {
	        if (isEmpty()) {
	            System.out.println("Stack is empty. Nothing to peek.");
	            return -1;
	        } else {
	            return stackArray[top];
	        }
	    }
	    public boolean isEmpty() {
	        return (top == -1);
	    }
	    public boolean isFull() {
	        return (top == maxSize - 1);
	    }
	    public void printStack() {
	        if (isEmpty()) {
	            System.out.println("Stack is empty.");
	        } else {
	            System.out.print("Stack (top to bottom): ");
	            for (int i = top; i >= 0; i--) {
	                System.out.print(stackArray[i] + " ");
	            }
	            System.out.println();
	        }
	    }
	    public static void main(String[] args) {
	        stacks myStack = new stacks(5);
	        myStack.push(10);
	        myStack.push(20);
	        myStack.push(30);
	        myStack.printStack();

	        System.out.println("Popped: " + myStack.pop());
	        myStack.printStack();

	        System.out.println("Top element: " + myStack.peek());
	    }
	}