public class LLMain{
	public static void main(String[] args){
		//CustomLinkedList list = new CustomLinkedList();
		//list.insertFirst(16);
		//list.insertFirst(8);
		//list.insertFirst(3);
		//list.insertFirst(4);
	
		//list.display();

		//list.insertLast(18);
		//list.display();

		//list.insert(5,3);
		//list.display();

		//System.out.println(list.deleteFirst());
		//list.display();
		//System.out.println(list.deleteLast());
		//list.display();

		//System.out.println(list.delete(3));
		//list.display();

		//System.out.println(list.sizeLL());
//----------------------------------------------------------------------------
		/*RemoveDuplicatesLL list = new RemoveDuplicatesLL();
		list.insertLast(1);
		list.insertLast(1);
		list.insertLast(2);
		list.insertLast(3);
		list.insertLast(3);
		list.insertLast(4);

		list.display();

		list.removeDups();
		list.display();*/
//-----------------------------------------------------------------------------
		/*MergeSortedLL list1 = new MergeSortedLL();
		list1.insertLast(1);
		list1.insertLast(2);
		list1.insertLast(4);
		list1.insertLast(5);

		MergeSortedLL list2 = new MergeSortedLL();
		list2.insertLast(1);
		list2.insertLast(3);
		list2.insertLast(4);
		list2.insertLast(6);

		MergeSortedLL merge = list1.mergeLL(list1, list2);
		
		merge.display();*/
//----------------------------------------------------------------------------

		LinkedListCycle list = new LinkedListCycle();
		list.insertLast(1);
		list.insertLast(2);
		list.insertLast(3);
		list.insertLast(2);

		System.out.println(list.hasCycle());
	}
}