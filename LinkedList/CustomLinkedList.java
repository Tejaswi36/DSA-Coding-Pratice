public class CustomLinkedList{
	private Node head;
	private Node tail;
	private int size;
	
	public CustomLinkedList(){
		this.size = 0;
	}
	
	private class Node{
		private int val;
		private Node next;
	
		public Node(int val){
			this.val = val;
		}
	
		public Node(int val, Node next){
			this.val = val;
			this.next = next;
		}
	}

	//Insertion at First Position
	public void insertFirst(int val){
		Node newNode = new Node(val);
		if(head == null){              //If list is Empty
			head = newNode;
			tail = newNode;
		}else{
			newNode.next = head;
			head = newNode;
		}

		size++;;	
	}

	//Insertion at Last position	
	public void insertLast(int val){
		Node newNode = new Node(val);
		if(tail == null){
			insertFirst(val);
		}else{
			tail.next  = newNode;
			tail = newNode;	
		}

		size++;
	}

	//Insertion at specific position	
	public void insert(int val, int pos){
		if(pos == 0) insertFirst(val);
		else if(pos == size) insertLast(val);
		else{
			Node newNode = new Node(val);
			Node temp = head;
			for(int i = 0 ; i < pos - 1 ; i++){
				temp = temp.next;
			}

			newNode.next = temp.next;
			temp.next = newNode;

			size++;
		}
	}


	//Deletion at First position
	public int deleteFirst(){
		if(head == null){
			return -1;
		}
		int deleteItm = head.val;
		if(head == tail){
			head = null;
			tail = null;
		}else{
			head = head.next;
		}
		size--;
		return deleteItm;	
	}

	//Deletion at last position
	public int deleteLast(){
		if(head == null){
			return -1;
		}
		int deleteItm = tail.val;
		if(head == tail){
			head = null;
			tail = null;
		}else{
			Node temp = head;
			while(temp.next != tail){
				temp = temp.next;
			}
			tail = temp;
			tail.next = null;
		}
		size--;
		return deleteItm;
	}	
	
	//Deletion at specific position
	public int delete(int pos){
		if(pos == 0) return deleteFirst();
		if(pos == size-1) return deleteLast();
		Node temp = head;
		for(int i = 0; i < pos - 1; i++){
			temp = temp.next;
		}
		int deleteItm = temp.next.val;
		temp.next = temp.next.next;

		size--;
		return deleteItm;		
	}

	//Display linked list
	public void display(){
		Node temp = head;
		while(temp != null){
			System.out.print(temp.val+" -->");
			temp = temp.next;
		}
		System.out.print("END");
	}

	public int sizeLL(){
		return size;
	}

} 
