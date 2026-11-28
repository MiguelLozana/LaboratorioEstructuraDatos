package hashtables;

public class HashNode<T> {
	final static String OPEN_NODE_STRING = "{";
	final static String CLOSE_NODE_STRING = "}";
	final static String NODE_SEPARATOR_STRING = "|";
	final static String NULL_ELEMENT_STRING = "-";
	
	T element;
	Status status;
	
	
	/* ===========================
	 *  
	 *  Constructor
	 *
	  ============================*/
	
	public HashNode() {
		this.element = null;
		this.status = Status.EMPTY;
		
	}
	
	/* ===========================
	 *  
	 *  Getters y setters atributos
	 *
	  ============================*/
	
	
	public T getElement() {
		return element;
	}
	public void setElement(T element) {
		this.element = element;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	
	public String toString() {
		return OPEN_NODE_STRING + status.name().charAt(0) + element + CLOSE_NODE_STRING;
	}
}
