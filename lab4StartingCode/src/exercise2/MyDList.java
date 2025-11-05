package exercise2;

public class MyDList<E>
{

	private MyNode<E> head;
	private MyNode<E> tail;
	private int size;
	
	//constructor
	public MyDList() {
		head = null;
		tail = null;
		size = 0;
	}
	
	//Returns the head of the list
	public MyNode<E> getHead(){
		return head;
	}
	
	//Places the item at the head of the list and increases the size variable by one
	public void addFirst(E item) {
		MyNode<E> newNode = new MyNode<>(item);
		
		if(isEmpty()) {
			head = newNode;
			tail = newNode;
		}
		else {
			newNode.setNext(head);
			head.setPrev(newNode);
			head = newNode;
		}
		size++;
	}

	//Places the item at the tail of the list and increases the size variable by one
	public void addLast(E item) {
		MyNode<E> newNode = new MyNode<>(item);
		
		if(isEmpty()) {
			head = newNode;
			tail = newNode;
		}
		else {
			tail.setNext(newNode);
			newNode.setPrev(tail);
			tail = newNode;
		}
		size++;
	}
	
	//Removes the item at the head list and decreases the size variable by one
	public E removeFirst() {
		E data = head.getElement();
		head = head.getNext();
		if(head != null) {
			head.setPrev(null);
		}
		else {
			tail = null;
		}
		size--;
		return data;
	}
	
	//Removes the item of the tail of the list and decreases the size variable by one
	public E removeLast() {
		E data = tail.getElement();
		tail = tail.getPrev();
		if(tail != null) {
			tail.setNext(null);
		}
		else {
			head = null;
		}
		size--;
		return data;
	}
	
	//Returns the size of the list
	public int size() {
		return size;
	}
	
	//Checks if the list is empty
	public boolean isEmpty(){
		return size == 0;
	}
	
	
}
