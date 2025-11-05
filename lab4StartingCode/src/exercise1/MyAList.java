package exercise1;

import java.util.ArrayList;
import java.util.Iterator;

public class MyAList<E> implements Iterable<E>
{
	private ArrayList<E> list;
	
	//Constructor
	public MyAList(){
		list = new ArrayList();
	}
	
	//Adds item to the array list
	public void add(E item) {
		list.add(item);
	}
	
	//Adds all items in parameter into the array list
	public void addAll(MyAList<E> items) {
		list.addAll(items.list);
	}
	
	//Gets the item at the given index
	public E get(int index) {
		return list.get(index);
	}
	
	//Removes the item at the given index
	public void remove(int index) {
		list.remove(index);
	}
	//Replaces the item at the index with the new item
	public void set(int index, E item) {
		list.set(index, item);
	}
	
	//Returns the size of the array list
	public int size() {
		return list.size();
	}
	
	//Returns as a boolean if the array list is empty
	public boolean isEmpty() {
		return list.isEmpty();
	}
	
	//Converts the array list to an array
	public Object[] toArray() {
		return list.toArray();
	}
	
	//Empties the array list
	public void clear() {
		list.clear();
	}
	
	@Override
	public Iterator<E> iterator()
	{
		return list.iterator();
	}
}
