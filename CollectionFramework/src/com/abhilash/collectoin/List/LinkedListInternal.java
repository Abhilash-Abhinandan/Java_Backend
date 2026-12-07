package com.abhilash.collectoin.List;

public class LinkedListInternal<E>{
	transient int size = 0;
	transient Node<E> first;
	transient Node<E> last;
	
	// public addFirst() method which again call linkFirst() private method
	public void addFirst(E e) {
		linkFirst(e);
	}
	
	// public addLast() method which again call linkLast() private method
	public void addLast(E e) {
		linkLast(e);
	}
	
	// Node class
	private static class Node<E> {
		E item;
		Node<E> next;
		Node<E> prev;
		
		Node(Node<E> prev, E item, Node<E> next) {
			this.item = item; // item = e
			this.next = next; // next = oldFirst
			this.prev = prev; // prev = null
		}
	}
	
	
	// linkFirst(); -> private (Will be called in the addFirst() public method)
	private void linkFirst(E e) {
		// save the current first node because we need to connect the new node to it
		final Node<E> oldFirst = first;
		
		final Node<E> newNode = new Node<E>(null, e, oldFirst);
		
		first = newNode;
		
		if(oldFirst == null) {
			last = newNode;
		} else {
			oldFirst.prev = newNode;
		}
		
		size++;
	}
	
	// linkLast(); -> private (will be called in the addLast() public method);
	private void linkLast(E e) {
		final Node<E> oldLast = last;
		
		final Node<E> newNode = new Node<E>(oldLast, e, null);
		
		last = newNode;
		
		if(oldLast == null) {
			first = newNode;
		} else {
			oldLast.next = newNode;
		}
		
		size++;
	}
	
	// linkBefore(); ->
	private void linkBefore(E e, Node<E> succ) {
		final Node<E> pred = succ.prev;
		
		final Node<E> newNode = new Node<E>(pred, e, succ);
		
		last = newNode;
		
		if(pred == null) {
			first = newNode;
		} else {
			pred.next = newNode;
		}
		
		size++;
	}
	
	// unlink(x);
	
}
