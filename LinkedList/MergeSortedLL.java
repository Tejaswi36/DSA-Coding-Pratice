class MergeSortedLL{
	private Node head;
	private Node tail;
	private int size;
	
	public MergeSortedLL(){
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

	public MergeSortedLL mergeLL(MergeSortedLL list1, MergeSortedLL list2){
		Node first = list1.head;
		Node second = list2.head;

		MergeSortedLL merge = new MergeSortedLL();
	
		while(first != null && second != null){
			if(first.val <= second.val){
				merge.insertLast(first.val);
				first = first.next;
			}else{
				merge.insertLast(second.val);
				second = second.next;
			}
		}

		while(first != null){
			merge.insertLast(first.val);
			first = first.next;
		}

		while(second != null){
			merge.insertLast(second.val);
			second = second.next;
		}

		return merge;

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