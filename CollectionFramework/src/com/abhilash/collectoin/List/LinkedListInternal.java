package com.abhilash.collectoin.List;

public class LinkedListInternal<E>{
	transient int size = 0;
	transient Node<E> first;
	transient Node<E> last;
	
	// Node class
	private static class Node<E> {
		E item;
		Node<E> next;
		Node<E> prev;
		
		Node(Node<E> prev, E item, Node<E> next) {
			this.item = item;
			this.next = next;
			this.prev = prev;
		}
	}
}
