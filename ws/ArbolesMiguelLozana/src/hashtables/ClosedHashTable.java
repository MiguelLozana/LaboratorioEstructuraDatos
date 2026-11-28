package hashtables;

public class ClosedHashTable<T> extends AbstractHashTable<T> implements HashTable<T> {
	
	HashNode<T>[] associativeArray;
	HashStrategy hashStrategy;
	int Rvalue;
	
	
	
	/* ===========================
	 *  
	 *  Constructor
	 *
	  ============================*/
	
	public ClosedHashTable(int capacityB, HashStrategy hashStrategy) {
		if(hashStrategy == null) {
			throw new NullPointerException("No puede ser estrategia nula");
		}
		
		if 	(capacityB < 3) {
			throw new IllegalArgumentException("Valor menor de 3, invalido");
		}
		if 	(!isPrimeNumber(capacityB)) {
			capacityB = getNextPrimeNumber(capacityB);
		}
	
		this.associativeArray = new HashNode[capacityB];
		this.hashStrategy = hashStrategy;
		this.capacityB = capacityB;
		this.Rvalue = getPreviousPrimeNumber(capacityB);
		rellenar();
		
		
	}

	
	/* ===========================
	 *  
	 *  Getters y setters atributos
	 *
	  ============================*/

	public HashNode<T>[] getAssociativeArray() {
		return associativeArray;
	}

	public void setAssociativeArray(HashNode<T>[] associativeArray) {
		this.associativeArray = associativeArray;
	}




	public HashStrategy getHashStrategy() {
		return hashStrategy;
	}




	public void setHashStrategy(HashStrategy hashStrategy) {
		this.hashStrategy = hashStrategy;
	}

	/* ===========================
	 *  
	 *  Heredados
	 *
	  ============================*/


//	@Override
//	public boolean add(T element) {
//		// TODO Auto-generated method stub
//		return false;
//	}
//	@Override
//	public boolean search(T element) {
//		// TODO Auto-generated method stub
//		return false;
//	}
//	@Override
//	public boolean remove(T element) {
//		// TODO Auto-generated method stub
//		return false;
//	}
	@Override
	protected int hashFunction(T element, int attempts) {
		if (attempts > capacityB) {
			throw new IllegalArgumentException("intentos mas que capacidad");
		}		
		if (this.hashStrategy.equals(HashStrategy.LINEAR_PROBING)) {
			return linearProbing(element.hashCode(), attempts);
			
		}else if (this.hashStrategy.equals(HashStrategy.QUADRATIC_PROBING)) {
			return quadraticProbing(element.hashCode(), attempts);
	
		}
		return doubleHashing(element.hashCode(), attempts);

	}
	/* ===========================
	 *  
	 *  Metodos publicos 
	 *
	  ============================*/
	protected int linearProbing(int hash, int attemp) {
		checkParam(attemp);
		if (attemp > capacityB) {
			throw new IllegalArgumentException("intentos mas que capacidad");
		}
		return Math.floorMod((((long)hash + attemp )),capacityB);
	}
	protected int quadraticProbing(int hash, int attemp) {
		if (attemp > capacityB) {
			throw new IllegalArgumentException("intentos mas que capacidad");
		}
		checkParam(attemp);
		return Math.floorMod((((long)hash + attemp * attemp )),capacityB);
	}
	protected int doubleHashing(int hash, int attemp) {
		if (attemp > capacityB) {
			throw new IllegalArgumentException("intentos mas que capacidad");
		}
		checkParam(attemp);
		return Math.floorMod(hash + attemp * jumpFunctionH(hash), capacityB);
		//return Math.floorMod(((hash + attemp * jumpFunctionH(hash))),capacityB);
	}
	

	protected int jumpFunctionH(int hash) {
		return  Rvalue - Math.floorMod( hash , Rvalue);
	}

	/* ===========================
	 *  
	 *  Busacr / eliminar
	 *
	  ============================*/
	protected HashNode<T> findMatchingNode(T element){
		int attemp = 0;
		
		while(attemp <= capacityB++ ) {
			int pos = hashFunction(element, attemp);
			HashNode<T> nodo = associativeArray[pos];
			if (nodo== null) {
				return null;
			}if (nodo.element == element) {
				return nodo;
			}
		}
		return null;		
	}
	
	public boolean search(T element) {
		HashNode<T> searched = findMatchingNode(element);
		if (searched == null || searched.getStatus().equals(Status.DELETED)) {
			return false;
		}
		return true;
	}
	protected void removeElementFromNode(HashNode<T> node) {
		node.setStatus(Status.DELETED);
		this.elementNumber--;
		
	}
	public boolean remove(T element) {
		HashNode<T> searched = findMatchingNode(element);
		if (searched == null || searched.getStatus().equals(Status.DELETED)) {
			return false;
		}
		return true;
		
	}
	/* ===========================
	 *  
	 *  Privados
	 *
	  ============================*/
	private void rellenar(){
		for (int i = 0; i < associativeArray.length; i++) {
			associativeArray[i] = new HashNode<>();
		}
	}
	private void checkParam(int attemp) {
		if (attemp < 0) {
			throw new IllegalArgumentException("Numero de intentos neativos");
		}
		
	}

}
