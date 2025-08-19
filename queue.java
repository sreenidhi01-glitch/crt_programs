package cse;
class circular_queue {
	    int[] queue;
	    int front;
	    int rear;
	    int size;
	    int capacity;

	    circular_queue(int capacity) {
	        this.capacity = capacity;
	        queue = new int[capacity];
	        front = -1;
	        rear = -1;
	        size = 0;
	    }

	    boolean isFull() {
	        return size == capacity;
	    }

	    boolean isEmpty() {
	        return size == 0;
	    }

	    void enqueue(int value) {
	        if (isFull()) {
	            System.out.println("Queue is full. Cannot enqueue " + value);
	            return;
	        }

	        if (front == -1) {
	            front = 0;
	        }

	        rear = (rear + 1) % capacity;
	        queue[rear] = value;
	        size++;
	    }

	    int dequeue() {
	        if (isEmpty()) {
	            System.out.println("Queue is empty. Cannot dequeue.");
	            return -1;
	        }

	        int removedValue = queue[front];
	        front = (front + 1) % capacity;
	        size--;

	        if (size == 0) {
	            front = -1;
	            rear = -1;
	        }

	        return removedValue;
	    }

	    void display() {
	        if (isEmpty()) {
	            System.out.println("Queue is empty.");
	            return;
	        }

	        System.out.print("Queue elements: ");
	        for (int i = 0; i < size; i++) {
	            System.out.print(queue[(front + i) % capacity] + " ");
	        }
	        System.out.println();
	    }

	    int peek() {
	        if (isEmpty()) {
	            System.out.println("Queue is empty.");
	            return -1;
	        }
	        return queue[front];
	    }

	    int getSize() {
	        return size;
	    }
	}
class queue {
    public static void main(String[] args) {
        circular_queue cq = new circular_queue(5);

        cq.enqueue(1);
        cq.enqueue(2);
        cq.enqueue(3);
        cq.enqueue(4);
        cq.enqueue(5);

        cq.display();

        cq.dequeue();
        cq.dequeue();

        cq.display();

        cq.enqueue(6);
        cq.enqueue(7);

        cq.display(); 

        System.out.println("Front element: " + cq.peek());
    }
}

