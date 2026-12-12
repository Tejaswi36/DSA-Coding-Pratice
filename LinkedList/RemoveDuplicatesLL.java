class RemoveDuplicatesLL{
	private Node head;
	private Node tail;
	private int size;
	
	public RemoveDuplicatesLL(){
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


	public void insertLast(int val){
		Node newNode = new Node(val);
		if(tail == null){
			head = newNode;
			tail = newNode;
		}else{
			tail.next  = newNode;
			tail = newNode;	
		}

		size++;
	}


	public void removeDups(){
		Node temp = head;
		while(temp != null && temp.next != null){
			if(temp.val == temp.next.val){
				temp.next = temp.next.next;
				size--;
			}else{
				temp = temp.next;
			}
		}
		tail = temp;
	}

	public void display(){
		Node temp = head;
		while(temp != null){
			System.out.print(temp.val+"-->");
			temp = temp.next;
		}
		System.out.print("END");
		System.out.println();
	}
}