package queue;

import java.util.Arrays;

public class MinimumBinaryHeap<T extends Comparable> implements PriorityQueue<T>{
	public static final int NO_CHILD = -1;
	public static final int NO_PARENT= -1;
	
	private T[] heap;
	private int size;
	private int capacity;
	
	
	
	/* ====================
	 * 
	 *  Constructor 
	 *  
	 * ====================*/
	
	public MinimumBinaryHeap(int capacity){
		 this.capacity = capacity;
		 this.size= 0 ;
		 this.heap = (T[]) new Comparable[capacity];
	}
	
	public void setHeap(T[] heap) {
		this.heap = heap;
		this.size = heap.length;
		this.capacity = heap.length;
	}
	
	
	/* ====================
	 * 
	 *  Busqueda
	 *   
	 * ====================*/
	public int getParentIndex(int elementIndex) {
		checkParam(elementIndex);
		
		
		if( elementIndex == 0) {
			return NO_PARENT; // NO HAY PADRE NO SE QUE SE DEVUELVE 
		}
		int posPadre = (elementIndex - 1 )/ 2;
		return posPadre;
	}
	
	
	int getLeftChildIndex(int elementIndex) {
		checkParam(elementIndex);
		int pos = 2 * elementIndex + 1;
		if (pos < size ) {
			return pos;
		} 
		 return NO_CHILD ;//NO TIENE HIJO 
	}
	int getRightChildIndex(int elementIndex) {
		checkParam(elementIndex);
		int pos = 2 * elementIndex + 2;
		if (pos < size ) {
			return pos;
		} 
		 return NO_CHILD ;//NO TIENE HIJO 
	}
	
	/* ====================
	 * 
	 *  Comparar
	 *   
	 * ====================*/
	boolean hasGreaterValueThan(int comparedIndex, int referenceIndex) {
		checkParam(comparedIndex);
		checkParam(referenceIndex);
		
		T referenceValue = heap[referenceIndex];
		T compared = heap[comparedIndex];
		return compared.compareTo(referenceValue) > 0 ;
		
	}
	int getChildIndexWithLowestValue(int elementIndex) {
		checkParam(elementIndex);
		int posIzqHijo = getLeftChildIndex(elementIndex);
		int posDchHijo = getRightChildIndex(elementIndex);
		
		if (posIzqHijo == NO_CHILD) {
			return NO_CHILD;
			
		}else if (posDchHijo == NO_CHILD) {
			return posIzqHijo;
		}else if (hasGreaterValueThan(posIzqHijo,posDchHijo)) {
			return posDchHijo;
		}
		return posIzqHijo;

	}
	
	/* ====================
	 * 
	 *  Anadir y filtrar 
	 *  
	 * ====================*/
	
	public void insert(T elemento) {
		if (size == capacity) {
			throw new IllegalStateException();
		}
		if (elemento == null) {
			throw new NullPointerException();
		}
		heap[size] = elemento;
		size++;
		filterUp(size -1);
		
	}
	void swapElements(int index1, int index2) {
		checkParam(index2);
		checkParam(index1);
		
		T elemet1 = heap[index1];
		T elemet2 = heap[index2];
		
		heap[index1] = elemet2;
		heap[index2] = elemet1;
	}
	void filterUp(int elementIndex) {
		checkParam(elementIndex);
		
		int parentIndex = getParentIndex(elementIndex);
		if (parentIndex != NO_PARENT && hasGreaterValueThan(parentIndex , elementIndex)) {
			swapElements(elementIndex, parentIndex);
			filterUp(parentIndex);
		}
	}
	/* ====================
	 * 
	 *  Extraer
	 *  
	 * ====================*/
	
	public T extract() {
		if (size == 0) {
			throw new IllegalStateException();
		}
		
		T root = heap[0];
		size--;
		heap[0] = heap[size];
		
		if (size > 0) {
			filterDown(0);
		}
		return root;
		
	}
	void filterDown(int elementIndex) {
		//checkParam(elementIndex);
		int lowestChild = getChildIndexWithLowestValue(elementIndex);
	
		if (lowestChild != NO_CHILD  && hasGreaterValueThan(elementIndex, lowestChild)) {
			swapElements(lowestChild ,elementIndex );
			filterDown(lowestChild);
		}
		
	}
	/* ====================
	 * 
	 *  Metodos informativos 
	 *  
	 * ====================*/
	
	
	public String toString() {
		return Arrays.toString(Arrays.copyOf(heap, size));
		}


	public boolean isEmpty(){
		return this.size == 0;
	}
	
	private void checkParam(int index) {
		if (index < 0 || index >= size) {
			throw new IllegalArgumentException();
		}
	}

	@Override
	public int getSize() {
     
		return this.size;
	}
}
