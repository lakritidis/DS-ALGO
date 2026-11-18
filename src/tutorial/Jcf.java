package tutorial;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Iterator;


public class Jcf {
	public void arrayList_example() {
		System.out.println("\n== ΠΑΡΑΔΕΙΓΜΑ 1 ΧΡΗΣΗΣ ArrayList ==");
		ArrayList<String> myArrayList = new ArrayList<String>(); 

		myArrayList.add("ice cream");
		myArrayList.add("pan cakes");
		myArrayList.add("apple pie");
		myArrayList.add("καρυδόπιτα");
		myArrayList.add("τάρτα");
		System.out.println(myArrayList);	// εμφάνιση στοιχείων
		myArrayList.remove("pan cakes");	// διαγραφή στοιχείου
		myArrayList.remove("τάρτα");

		System.out.println(myArrayList);	// εμφάνιση στοιχείων
		myArrayList.remove(1);				// διαγραφή 2ου στοιχείου
		System.out.println(myArrayList);	// εμφάνιση στοιχείων
	}

	public void arrayList_example2() {
		System.out.println("\n== ΠΑΡΑΔΕΙΓΜΑ 2 ΧΡΗΣΗΣ ArrayList ==");
		ArrayList<String> myArrayList = new ArrayList<String>();
		myArrayList.add("ice cream");
		myArrayList.add("pan cakes");
		myArrayList.add("apple pie");
		myArrayList.add("τάρτα");
		myArrayList.add("καρυδόπιτα");
		System.out.println("Πλήθος στοιχείων: " + myArrayList.size());
		System.out.println("Αρχικό ArrayList:"); // Εμφάνιση στοιχείων
		for (String str : myArrayList) {
			System.out.println(str);
		}

		Collections.sort(myArrayList);			// Ταξινόμηση σε αύξουσα σειρά
		System.out.println("Ταξινομημένο ArrayList:"); 
		for(String str : myArrayList) {			// Εμφάνιση στοιχείων
			System.out.println(str);
		}
	}

	public void LinkedList_example() {
		System.out.println("\n== ΠΑΡΑΔΕΙΓΜΑ 1 ΧΡΗΣΗΣ LinkedList ==");
		LinkedList<String> myLinkedList = new LinkedList<String>(); 
		myLinkedList.add("ice cream");
		myLinkedList.add("pan cakes");
		myLinkedList.add("apple pie");
		System.out.println(myLinkedList);	// εμφάνιση στοιχείων

		myLinkedList.addFirst("καρυδόπιτα");
		myLinkedList.addLast("τάρτα");
		System.out.println(myLinkedList);	// εμφάνιση στοιχείων

		myLinkedList.remove("apple pie");	// διαγραφή στοιχείου
		System.out.println(myLinkedList);	// εμφάνιση στοιχείων

		myLinkedList.remove(1);				// διαγραφή 2ου στοιχείου
		System.out.println(myLinkedList);	// εμφάνιση στοιχείων

		myLinkedList.set(2, "τούρτα");		// αλλαγή του 3ου στοιχείου 
		System.out.println(myLinkedList);	// εμφάνιση στοιχείων
	}

	public void LinkedList_example2() {
		System.out.println("\n== ΠΑΡΑΔΕΙΓΜΑ 2 ΧΡΗΣΗΣ LinkedList ==");
		LinkedList<String> myLinkedList1 = new LinkedList<String>(); 
		myLinkedList1.add("ice cream");
		myLinkedList1.add("pan cakes");
		System.out.println("Πλήθος στοιχείων 1ης λίστας: " + myLinkedList1.size());

		LinkedList<String> myLinkedList2 = new LinkedList<String>(); 
		myLinkedList2.add("apple pie");
		myLinkedList2.add("τάρτα");
		myLinkedList2.add("καρυδόπιτα");
		System.out.println("Πλήθος στοιχείων 2ης λιστας: " + myLinkedList2.size());

		myLinkedList1.addAll(myLinkedList2);		// προσθήκη 2ης λίστας στην 1η
		System.out.println("Πλήθος στοιχείων 1ης λίστας: " + myLinkedList1.size());
		System.out.println("Η λίστα περιέχει το στοιχείο 'ταρτα': " + myLinkedList1.contains("τάρτα"));
		System.out.println("Αρχική LinkedList:");	// Εμφανίση στοιχείων

		ListIterator<String> it = myLinkedList1.listIterator(); // LinkedList Ιterator
		while(it.hasNext()) {
			System.out.print(it.next() + " ");
		}
		System.out.println("");

		Collections.sort(myLinkedList1); // Ταξινόμηση σε αύξουσα σειρά
		System.out.println("Ταξινομημένη LinkedList σε reverse order:");
		while(it.hasPrevious()) { // Iterating LinkedList
			System.out.print(it.previous() + " ");
		}
	}

	public void QueueLinkedList_example() {
		System.out.println("\n== ΠΑΡΑΔΕΙΓΜΑ ΥΛΟΠΟΙΗΣΗΣ ΔΟΜΗΣ FIFO ΜΕ LinkedList ==");
		// Το Queue είναι interface.
		// Δημιουργούμε ένα στιγμιότυπο LinkedList και το αναθέτουμε στο Queue.
		Queue<String> myLinkedListQueue = new LinkedList<String>();

		myLinkedListQueue.add("ice cream");
		myLinkedListQueue.add("pan cakes");
		myLinkedListQueue.add("apple pie");
		System.out.println(myLinkedListQueue); //εμφάνιση στοιχείων

		myLinkedListQueue.add("καρυδόπιτα");
		myLinkedListQueue.add("τάρτα");
		System.out.println(myLinkedListQueue); //εμφάνιση στοιχείων

		// Επιστρέφει και αφαιρεί το αντικείμενο στην κεφαλή
		System.out.println(myLinkedListQueue.remove()); 
		System.out.println(myLinkedListQueue); //εμφάνιση στοιχείων

		// Επιστρέφει και αφαιρεί το αντικείμενο στην κεφαλή
		System.out.println(myLinkedListQueue.poll()); 
		System.out.println(myLinkedListQueue); //εμφάνιση στοιχείων

		// Επιστρέφει χωρίς να αφαιρέσει το αντικείμενο στην κεφαλή
		System.out.println(myLinkedListQueue.peek()); 
		System.out.println(myLinkedListQueue); //εμφάνιση στοιχείων
	}

	public void PriorityQueue_example() {
		System.out.println("\n== ΠΑΡΑΔΕΙΓΜΑ ΧΡΗΣΗΣ PriorityQueue ==");
		PriorityQueue<String> myPriorityQueue = new PriorityQueue<String>(5, new pqComparator());
		myPriorityQueue.add("ice cream");
		myPriorityQueue.add("cupcakes");
		myPriorityQueue.add("apple pies");
		myPriorityQueue.add("μέλι");
		myPriorityQueue.add("τάρτα");

		while (myPriorityQueue.size() != 0) {
			System.out.println(myPriorityQueue.poll());
		}
	}

	public void HashSet_example() {
		System.out.println("\n== ΠΑΡΑΔΕΙΓΜΑ ΧΡΗΣΗΣ HashSet ==");

		HashSet<String> myHashSet = new HashSet<String>(3); 
		myHashSet.add("ice cream");
		myHashSet.add("pan cakes");
		myHashSet.add("καρυδόπιτα");
		myHashSet.add("apple pie");
		myHashSet.add("τάρτα");
		myHashSet.add("τάρτα");
		System.out.println(myHashSet);	// εμφάνιση στοιχείων

		myHashSet.remove("pan cakes");	// διαγραφή στοιχείου
		myHashSet.forEach(System.out::println);
	}

	public void TreeSet_example() {
		System.out.println("\n== ΠΑΡΑΔΕΙΓΜΑ ΧΡΗΣΗΣ TreeSet ==");

		TreeSet<String> myTreeSet = new TreeSet<String>(); 
		myTreeSet.add("ice cream");
		myTreeSet.add("pan cakes");
		myTreeSet.add("καρυδόπιτα");
		myTreeSet.add("apple pie");
		myTreeSet.add("τάρτα");
		myTreeSet.add("τάρτα");
		System.out.println(myTreeSet);	// εμφάνιση στοιχείων

		myTreeSet.remove("pan cakes");	// διαγραφή στοιχείου
		myTreeSet.forEach(System.out::println);
	}

	public void HashMap_example() {
		System.out.println("\n== ΠΑΡΑΔΕΙΓΜΑ ΧΡΗΣΗΣ HashMap ==");

		HashMap<Integer, String> myHashMap = new HashMap<Integer, String>();
		myHashMap.put(1, "ice cream");
		myHashMap.put(2, "pan cakes");
		myHashMap.put(3, "καρυδόπιτα");
		myHashMap.put(4, "apple pie");
		myHashMap.put(5, "τάρτα");
		myHashMap.put(6, "τάρτα");
		System.out.println(myHashMap);	// εμφάνιση στοιχείων

		myHashMap.remove(6);			// διαγραφή στοιχείου
		System.out.println(myHashMap);	// εμφάνιση στοιχείων

		myHashMap.values().forEach(System.out::println);
		myHashMap.keySet().forEach(System.out::println);
		
		Set<Integer> tmp = myHashMap.keySet();
		Iterator<Integer> it = tmp.iterator();
		while (it.hasNext()) {
			System.out.print(myHashMap.get(it.next()) + " ");
		}
	}

	public void TreeMap_example() {
		System.out.println("\n== ΠΑΡΑΔΕΙΓΜΑ ΧΡΗΣΗΣ TreeMap ==");

		TreeMap<Integer, String> myTreeMap = new TreeMap<Integer, String>();
		myTreeMap.put(1, "ice cream");
		myTreeMap.put(2, "pan cakes");
		myTreeMap.put(3, "καρυδόπιτα");
		myTreeMap.put(4, "apple pie");
		myTreeMap.put(5, "τάρτα");
		myTreeMap.put(6, "τάρτα");
		System.out.println(myTreeMap);	// εμφάνιση στοιχείων

		myTreeMap.remove(6);			// διαγραφή στοιχείου
		System.out.println(myTreeMap);	// εμφάνιση στοιχείων
		for (Integer key : myTreeMap.keySet()) {
			System.out.println("key is: " + key + " value is: " + myTreeMap.get(key));
		}
	}
}
