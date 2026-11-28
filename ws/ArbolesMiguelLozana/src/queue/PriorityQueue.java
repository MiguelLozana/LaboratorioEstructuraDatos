package queue;

public interface PriorityQueue<T> {
	void insert(T element);
	boolean isEmpty();
	int getSize();
	T extract();
}
