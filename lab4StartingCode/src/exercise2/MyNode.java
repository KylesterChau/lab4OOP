package exercise2;

public class MyNode<E>
{

	private E element;
	private MyNode<E> next;
	private MyNode<E> prev;
	
	//Constructor
	public MyNode(E element) {
		this.element = element;
		this.prev = null;
		this.next = null;
	}

	//Returns the current item
	public E getElement() {
		return element;
	}
	
	//sets the current element
	public void setElement(E element) {
		this.element = element;
	}

	//Returns next item
	public MyNode<E> getNext() {
		return next;
	}
	//sets the next item
	public void setNext(MyNode<E> next) {
		this.next = next;
	}
	//Returns the previous item
	public MyNode<E> getPrev() {
		return prev;
	}
	//sets the previous item
	public void setPrev(MyNode<E> prev) {
		this.prev = prev;
	}
	

}
