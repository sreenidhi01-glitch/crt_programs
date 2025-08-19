// StackUsingArray.java
package cse;

public class StackUsingArray {
 private static final int MAX = 3;
 private int[] stack;
 private int top;
 public StackUsingArray() {
 stack = new int[MAX];
 top = -1;
 }
 public void push(int value) {
 if (top == MAX - 1) {
 System.out.println("Stack is full (Overflow).");
 } else {
 stack[++top] = value;
 System.out.println(value);
 }
 }
 public void pop() {
 if (top == -1) {
 System.out.println("Stack is empty (Underflow).");
 } else {

 System.out.println("Popped element: " + stack[top--]);
 }
 }
 public void peek() {
 if (top == -1) {
 System.out.println("Stack is empty.");
 } else {
 System.out.println("Top element: " + stack[top]);
 }
 }
 public boolean isEmpty() {
 return top == -1;
 }
 public boolean isFull() {
 return top == MAX - 1;
 }
 public void display() {
 if (isEmpty()) {
 System.out.println("Stack is empty.");
 } else {
 System.out.print("Stack elements: ");
 for (int i = top; i >= 0; i--) {
 System.out.print(stack[i] + " ");
 }
 System.out.println();
 }
 }
 public static void main(String[] args) {
 StackUsingArray stack = new StackUsingArray();

 System.out.println("=== Stack Implementation Using Arrays ===\n");
 stack.push(10);

 stack.push(20);
 stack.push(30);
 stack.display();
 stack.peek();
 stack.pop();
 stack.display();
 System.out.println("\nTesting overflow condition:");
 stack.push(40);
 stack.push(50); 
 }
}