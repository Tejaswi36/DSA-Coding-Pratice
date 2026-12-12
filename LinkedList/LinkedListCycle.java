class LinkedListCycle{
	private Node head;
	private Node tail;
	private int size;
	
	public LinkedListCycle(){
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

	
	public boolean hasCycle(){
		Node slow = head;
		Node fast = head;
		while(fast != null && fast.next != null){
			slow = slow.next;
			fast = fast.next.next;
			if(slow == fast){
				return true;
			}
		}

		return false;
	}

}