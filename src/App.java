import comparator.Comparator;

import items.*;

import tutorial.Artist;
import tutorial.Painter;
import tutorial.Jcf;

import lists.SearchNodeList;
import lists.SNode;
import lists.SinglyNodeList;

import trees.AvlTree;
import trees.BinarySearchTree;
import trees.RedBlackTree;
import trees.abTree;
import trees.abTNode;
import trees.MaxHeap;
import trees.MinHeap;

import hashing.hashOperator;
import hashing.hashingWithChaining;
import hashing.hashingWithLinearProbing;

import priorityQueues.BinomialQueue;
import priorityQueues.FibonacciHeap;

import graphs.GraphList;
import graphs.GraphMatrix;
import unionFind.*;


public class App {
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// Java Tutorials
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void JavaTutorial() {
		Artist picasso = new Artist();
		Artist dali = new Artist();

		Artist picasso2 = new Artist("Pablo","Picasso");
		Artist picasso3 = new Artist("Pablo","Picasso", "Oct 25,1881", "Malaga", "Apr 8,1973", "Mougins");
		Artist dali2 = new Artist("Salvador", "Dali","May 11 1904", "Figueres","Jan 23 1989", "Figueres");

		Painter elGreco = new Painter("Dominicos","Theotokopoulos","October 1, 1541","Herakleion","April 7, 1614","Toledo",115,"Mannerism");
		elGreco.displayArtistBio();

		picasso.displayArtistBio();
		picasso2.displayArtistBio();
		picasso3.displayArtistBio();

		dali.displayArtistBio();
		dali2.displayArtistBio();
		System.out.println("Style : "+elGreco.getStyle());
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// Java Collections Framework
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void JcfTutorial() {
		Jcf jcf = new Jcf();
		jcf.arrayList_example();
		jcf.arrayList_example2();
		jcf.LinkedList_example();
		jcf.LinkedList_example2();
		jcf.QueueLinkedList_example();
		jcf.PriorityQueue_example();
		jcf.HashSet_example();
		jcf.TreeSet_example();
		jcf.HashMap_example();
		jcf.TreeMap_example();
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// Sorting - Binary Search
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void checkSortingFunctions() {
		Integer [] a = {56, 78, 23, 12, 7, -100, 85, 94, 77, 23, 19, 60, 100, 1, -1};
		DSA_Array dsa = new DSA_Array(a);
		Integer key = 19;
		dsa.sort("mergesort", true);
		dsa.print_array();
		System.out.println("Key " + key + " was found at index " + dsa.BinarySearch(key));
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// LinkedList
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void checkLinkedLists() {
		SinglyNodeList[] My = {new SinglyNodeList(), new SinglyNodeList(), new SinglyNodeList()};
		int[][] A={{9, 3, 0, 10, 2, 5, 1, 4, 7, 6, 8},
				{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
				{10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0}};

		for(int j = 0; j < 3; j++)
			for(int i = 0; i < A[j].length; i++)
				My[j].insertFirst(A[j][i]);
 
		for(int i = 0; i < 3; i++) {
			System.out.println("" + i + " list");    	
			My[i].showList();     //ερώτημα a
			My[i].maxElement();   //ερώτημα b
			My[i].showList();
			My[i].minElement();   //ερώτημα c
			My[i].showList();
			My[i].listReversal(); //ερώτημα d
			My[i].showList();
		}
		My[0].insertFirst(100);
		My[0].showList();
	}

	public static SinglyNodeList createLinkedList() {
		SinglyNodeList myList = new SinglyNodeList();
		SNode node1 = myList.insertFirst(20);
		SNode node2 = myList.insertFirst(12);
		SNode node3 = myList.insertFirst(50);
		myList.insertAfter(node2, 100);
		myList.insertAfter(node1, 105);
		myList.insertAfter(node3, 77);
		myList.insertLast( 200);
		return myList;
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// DictionaryLinkedList
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void SearchNodeList_example() {
		// 1. Δημιουργία της λίστας που θα χρησιμοποιηθεί ως δομή λεξικού
		SearchNodeList My = new SearchNodeList(new Comparator());
		int[] Keys = {45, 17, 22};
		String [] Info = new String [] {"Info-45", "Info-17", "Info-22"};

		for(int i = 0; i < Keys.length; i++) {
			Item myItem = new Item(Keys[i], Info[i]);
			My.insertItem(myItem);
		}

		// 2. Eμφανίζει όλες τις εγγραφές της δομής
		System.out.println("\n\nEμφάνιση όλων των εγγραφών της δομής λεξικού");
		System.out.println("---------------------");
		My.showRecords();
		System.out.println("---------------------\n");

		// 3. Παραδείγματα κλήσης της findNode
		System.out.println("FindNode examples");
		int[] searchKeys = {16, 17, 22, 23, 45, 50};
		// κλήση της findNode με κλειδί 16
		for (int i = 0; i < searchKeys.length; i++) {
			int itemKey = searchKeys[i];
			System.out.print("Αναζήτηση κόμβου με κλειδί " + itemKey + "...");

			SNode tmp = My.findNode(itemKey);

			if (tmp == null) {
				System.out.println("Πιθανός προηγούμενος κόμβος του " + itemKey + ": null.");
			} else {
				Item tempItem = (Item)tmp.getElement();
				System.out.println("Πιθανός προηγούμενος κόμβος του " + itemKey + ": Κόμβος με κλειδί " + tempItem.getKey());
			}
		}
		System.out.println("\n");

		// 4. Παραδείγματα κλήσης της findInfo - Αναζήτηση πληροφοριών με βάση το κλειδί
		System.out.println("FindInfo examples");
		int[] searchKeys_sec = {16, 17, 22, 23, 45, 50};
		for (int i = 0; i < searchKeys_sec.length; i++) {
			int itemKey = searchKeys_sec[i];
			System.out.print("Αναζήτηση εγγραφής με κλειδί " + itemKey + "...");

			Item temp = (Item)My.findItem(itemKey);

			if (temp == null) {
				System.out.println("Δεν υπάρχει εγγραφή με κλειδί " + itemKey);
			} else {
				System.out.println("Βρέθηκε εγγραφή με κλειδί: " + itemKey + " και πληροφορίες: " + temp.getInfo());
			}
		}
		System.out.println("\n");

		// 5. Παραδείγματα κλήσης της insertItem - Εισαγωγή νέων εγγραφών
		System.out.println("InsertItem examples");
		Item [] insert_items = {new Item(41, "Info-41"), new Item(16, "Info-16"), new Item(50, "Info-50")};
		for (int i = 0; i < insert_items.length; i++) {
			Item newItem = insert_items[i];
			System.out.print("Εισαγωγή εγγραφής με κλειδί " + newItem.getKey() + " στο λεξικό... ");

			My.insertItem(newItem);

			// Εμφανίζει όλες τις εγγραφές της δομής
			System.out.println("Όλες οι εγγραφές στο λεξικό");
			My.showRecords();
		}
		System.out.println("\n");

		// 6. Παραδείγματα κλήσης της deleteItem - Διαγραφή εγγραφών
		System.out.println("DeleteItem examples");
		int [] deleteKeys = { 22, 20 };
		for (int i = 0; i < deleteKeys.length; i++) {
			int itemKey = deleteKeys[i];
			System.out.print("Διαγραφή εγγραφής με κλειδί " + itemKey + " από το λεξικό... ");

			if (My.deleteItem(itemKey)) {
				System.out.println("Η εγγραφή με κλειδί " + itemKey + " διαγράφηκε");
			} else {
				System.out.println("Παρουσιάστηκε σφάλμα κατά την προσπάθεια διαγραφής της εγγραφής με κλειδί " + itemKey);
			}
			// Εμφανίζει όλες τις εγγραφές της δομής
			System.out.println("Όλες οι εγγραφές στο λεξικό");
			My.showRecords();
		}
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// Tree Traversals
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void traversals_example(BinarySearchTree tree) {
		System.out.println();
		System.out.print("Pre-Order Traversal: ");
		tree.PreOrder();

		System.out.println();
		System.out.print("Post-Order Traversal: ");
		tree.PostOrder();

		System.out.println();
		System.out.print("In-Order Traversal: ");
		tree.InOrder();
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// Binary Search Tree
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static BinarySearchTree BSTree_example(boolean exec_deletions) {
		BinarySearchTree bst = new BinarySearchTree(new Comparator());
		bst.insertItem(new Item(6, "payload for key 6"));
		bst.insertItem(new Item(9, "payload for key 9"));
		bst.insertItem(new Item(14, "payload for key 14"));
		bst.insertItem(new Item(17, "payload for key 17"));
		bst.insertItem(new Item(5, "payload for key 5"));
		bst.insertItem(new Item(7, "payload for key 7"));
		bst.insertItem(new Item(16, "payload for key 16"));
		bst.insertItem(new Item(20, "payload for key 20"));
		bst.insertItem(new Item(18, "payload for key 18"));
		bst.insertItem(new Item(19, "payload for key 19"));
		bst.insertItem(new Item(4, "payload for key 4"));
		bst.insertItem(new Item(11, "payload for key 11"));

		if (exec_deletions) {
			bst.deleteItem(6);
			bst.deleteItem(9);
			bst.deleteItem(14);
			bst.deleteItem(4);
			bst.deleteItem(5);
			bst.deleteItem(20);
		}
		traversals_example(bst);
		return bst;
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// AVL Tree
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static AvlTree AvlTree_example(boolean exec_deletions) {
		AvlTree avl = new AvlTree(new Comparator());
		avl.insertItem(new AvlItem(6, "payload for key 6"));
		avl.insertItem(new AvlItem(9, "payload for key 9"));
		avl.insertItem(new AvlItem(14, "payload for key 14"));
		avl.insertItem(new AvlItem(17, "payload for key 17"));
		avl.insertItem(new AvlItem(5, "payload for key 5"));
		avl.insertItem(new AvlItem(7, "payload for key 7"));
		avl.insertItem(new AvlItem(16, "payload for key 16"));
		avl.insertItem(new AvlItem(20, "payload for key 20"));
		avl.insertItem(new AvlItem(18, "payload for key 18"));
		avl.insertItem(new AvlItem(19, "payload for key 19"));
		avl.insertItem(new AvlItem(4, "payload for key 4"));
		avl.insertItem(new AvlItem(11, "payload for key 11"));

		if (exec_deletions) {
			avl.deleteItem(6);
			avl.deleteItem(9);
			avl.deleteItem(14);
			avl.deleteItem(4);
			avl.deleteItem(5);
			avl.deleteItem(20);
		}
		traversals_example(avl);
		return avl;
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// Red-Black Tree
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static RedBlackTree RedBlackTree_example(boolean exec_deletions) {
		RedBlackTree rbt = new RedBlackTree(new Comparator());
		rbt.insertItem(new RedBlackItem(6, "payload for key 6", false));
		rbt.insertItem(new RedBlackItem(9, "payload for key 9", false));
		rbt.insertItem(new RedBlackItem(14, "payload for key 14", false));
		rbt.insertItem(new RedBlackItem(17, "payload for key 17", false));
		rbt.insertItem(new RedBlackItem(5, "payload for key 5", false));
		rbt.insertItem(new RedBlackItem(7, "payload for key 7", false));
		rbt.insertItem(new RedBlackItem(16, "payload for key 16", false));
		rbt.insertItem(new RedBlackItem(20, "payload for key 20", false));
		rbt.insertItem(new RedBlackItem(18, "payload for key 18", false));
		rbt.insertItem(new RedBlackItem(19, "payload for key 19", false));
		rbt.insertItem(new RedBlackItem(4, "payload for key 4", false));
		rbt.insertItem(new RedBlackItem(11, "payload for key 11", false));

		if (exec_deletions) {
			rbt.deleteItem(6);
			rbt.deleteItem(9);
			rbt.deleteItem(14);
			rbt.deleteItem(4);
			rbt.deleteItem(5);
			rbt.deleteItem(20);
		}
		traversals_example(rbt);
		return rbt;
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// (a,b)-Tree
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void abTree_example(boolean exec_deletions) {
		abTree abt = new abTree(2, 4, new Comparator());

		abt.insertItem(new Item(6, "payload for key 6"));
		abt.insertItem(new Item(9, "payload for key 9"));
		abt.insertItem(new Item(14, "payload for key 14"));
		abt.insertItem(new Item(17, "payload for key 17"));
		abt.insertItem(new Item(5, "payload for key 5"));
		abt.insertItem(new Item(7, "payload for key 7"));
		abt.insertItem(new Item(16, "payload for key 16"));
		abt.insertItem(new Item(20, "payload for key 20"));
		abt.insertItem(new Item(18, "payload for key 18"));
		abt.insertItem(new Item(19, "payload for key 19"));
		abt.insertItem(new Item(4, "payload for key 4"));
		abt.insertItem(new Item(11, "payload for key 11"));

		if (exec_deletions) {
			abt.deleteItem(6);
			abt.deleteItem(9);
			abt.deleteItem(14);
			abt.deleteItem(4);
			abt.deleteItem(5);
			abt.deleteItem(20);
			abt.deleteItem(17);
		}
		abt.showTree((abTNode)abt.root(), 0);
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// Hashing with linear chains
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void hashingWithChaining_example(boolean exec_deletions) {
		int tableSize = 7;
		hashingWithChaining hashTable = new hashingWithChaining(tableSize, new hashOperator(tableSize));

		hashTable.insertItem(new Item(6, "payload for key 6"));
		hashTable.insertItem(new Item(9, "payload for key 9"));
		hashTable.insertItem(new Item(14, "payload for key 14"));
		hashTable.insertItem(new Item(17, "payload for key 17"));
		hashTable.insertItem(new Item(5, "payload for key 5"));
		hashTable.insertItem(new Item(7, "payload for key 7"));
		hashTable.insertItem(new Item(16, "payload for key 16"));
		hashTable.insertItem(new Item(20, "payload for key 20"));
		hashTable.insertItem(new Item(18, "payload for key 18"));
		hashTable.insertItem(new Item(19, "payload for key 19"));
		hashTable.insertItem(new Item(4, "payload for key 4"));
		hashTable.insertItem(new Item(11, "payload for key 11"));

		if (exec_deletions) {
			hashTable.deleteItem(6);
			hashTable.deleteItem(9);
			hashTable.deleteItem(14);
			hashTable.deleteItem(4);
			hashTable.deleteItem(5);
			hashTable.deleteItem(20);
			hashTable.deleteItem(17);
		}
		hashTable.showHashTable();
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// Hashing with open addressing (linear probing)
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void hashingWithLinearProbing_example(boolean exec_deletions) {
		int tableSize = 13;
		hashingWithLinearProbing hashTable =
			new hashingWithLinearProbing(tableSize, new hashOperator(tableSize), new Comparator());

		hashTable.insertItem(new Item(6, "payload for key 6"));
		hashTable.insertItem(new Item(9, "payload for key 9"));
		hashTable.insertItem(new Item(14, "payload for key 14"));
		hashTable.insertItem(new Item(17, "payload for key 17"));
		hashTable.insertItem(new Item(5, "payload for key 5"));
		hashTable.insertItem(new Item(7, "payload for key 7"));
		hashTable.insertItem(new Item(16, "payload for key 16"));
		hashTable.insertItem(new Item(20, "payload for key 20"));
		hashTable.insertItem(new Item(18, "payload for key 18"));
		hashTable.insertItem(new Item(19, "payload for key 19"));
		hashTable.insertItem(new Item(4, "payload for key 4"));
		hashTable.insertItem(new Item(11, "payload for key 11"));

		if (exec_deletions) {
			hashTable.deleteItem(6);
			hashTable.deleteItem(9);
			hashTable.deleteItem(14);
			hashTable.deleteItem(4);
			hashTable.deleteItem(5);
			hashTable.deleteItem(20);
			hashTable.deleteItem(17);
		}

		hashTable.showHashTable();
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// Max heap (from DSArray / code in the slides)
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void MaxHeap_array_example(boolean exec_deletions) {
		Integer [] a = {56, 78, 23, 12, 7, -100, 85, 94, 77, 23, 19, 60, 100, 1, -1};
		DSA_Array dsa = new DSA_Array(a);
		dsa.makeHeap(0, a.length - 1);
		//dsa.print_array();

		dsa.heapSort(0, a.length - 1);
		//dsa.print_array();

		String [] strar = {"Π", "Α", "Ρ", "A", "Δ", "Ε", "Ι", "Γ", "Μ", "Α", "Δ", "Ι", "Α", "Τ", "Α", "Ξ", "Ε", "Ω", "Σ"};
		DSA_Array dsa_str = new DSA_Array(strar, true);

		dsa_str.heapify();
		dsa_str.print_array();
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// Binomial Queue
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void binomialQueue_example(boolean demostrate_meld, boolean exec_deletions) {
		System.out.println("Building a Binomial Queue...");
		BinomialQueue BQ = new BinomialQueue(new Comparator(), 8);
		BQ.insert(new Item(6, "payload for key 6"));
		BQ.insert(new Item(9, "payload for key 9"));
		BQ.insert(new Item(14, "payload for key 14"));
		BQ.insert(new Item(17, "payload for key 17"));
		BQ.insert(new Item(5, "payload for key 5"));
		BQ.insert(new Item(7, "payload for key 7"));
		BQ.insert(new Item(16, "payload for key 16"));
		BQ.insert(new Item(20, "payload for key 20"));
		BQ.insert(new Item(18, "payload for key 18"));
		BQ.insert(new Item(19, "payload for key 19"));
		BQ.insert(new Item(4, "payload for key 4"));
		BQ.insert(new Item(11, "payload for key 11"));
		BQ.showBQ();

		if (demostrate_meld) {
			System.out.println("\n\nBuilding a second Binomial Queue to demonstrate meld...");
			BinomialQueue BQ2 = new BinomialQueue(new Comparator(), 8);
			BQ2.insert(new Item(116, "payload for key 116"));
			BQ2.insert(new Item(119, "payload for key 119"));
			BQ2.insert(new Item(141, "payload for key 141"));
			BQ2.insert(new Item(171, "payload for key 171"));
			BQ2.insert(new Item(115, "payload for key 115"));
			BQ2.insert(new Item(117, "payload for key 117"));
			BQ2.insert(new Item(161, "payload for key 161"));
			BQ2.insert(new Item(120, "payload for key 120"));
			BQ2.insert(new Item(118, "payload for key 118"));
			BQ2.insert(new Item(119, "payload for key 119"));
			BQ2.insert(new Item(114, "payload for key 114"));
			BQ2.insert(new Item(111, "payload for key 111"));
			BQ2.insert(new Item(6, "payload for key 6"));
			BQ2.insert(new Item(9, "payload for key 9"));
			BQ2.insert(new Item(14, "payload for key 14"));
			BQ2.insert(new Item(17, "payload for key 17"));
			BQ2.insert(new Item(5, "payload for key 5"));
			BQ2.showBQ();

			System.out.println("\n\nMelding");
			BQ.meldBQ(BQ2);
			BQ.showBQ();
		}

		if (exec_deletions) {
			while (BQ.size() > 0) {
				System.out.println("\n\nRemoving min element...");
				BQ.removeMin();
				BQ.showBQ();
			}
		}
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// Fibonacci heap
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void fibonacciHeap_example(boolean demostrate_meld, boolean exec_deletions) {
		System.out.println("Building a Fibonacci Heap...");
		FibonacciHeap FH = new FibonacciHeap(new Comparator());
		FH.insert(new Item(6, "payload for key 6"));
		FH.insert(new Item(9, "payload for key 9"));
		FH.insert(new Item(14, "payload for key 14"));
		FH.insert(new Item(17, "payload for key 17"));
		FH.insert(new Item(5, "payload for key 5"));
		FH.insert(new Item(7, "payload for key 7"));
		FH.insert(new Item(16, "payload for key 16"));
		FH.insert(new Item(20, "payload for key 20"));
		FH.insert(new Item(18, "payload for key 18"));
		FH.insert(new Item(19, "payload for key 19"));
		FH.insert(new Item(4, "payload for key 4"));
		FH.insert(new Item(11, "payload for key 11"));
		FH.showFH();

		if (demostrate_meld) {
			System.out.println("\n\nBuilding a second Fibonacci Heap to demonstrate meld...");
			FibonacciHeap FH2 = new FibonacciHeap(new Comparator());
			FH2.insert(new Item(116, "payload for key 116"));
			FH2.insert(new Item(119, "payload for key 119"));
			FH2.insert(new Item(141, "payload for key 141"));
			FH2.insert(new Item(171, "payload for key 171"));
			FH2.insert(new Item(115, "payload for key 115"));
			FH2.insert(new Item(117, "payload for key 117"));
			FH2.insert(new Item(161, "payload for key 161"));
			FH2.insert(new Item(120, "payload for key 120"));
			FH2.insert(new Item(118, "payload for key 118"));
			FH2.insert(new Item(119, "payload for key 119"));
			FH2.insert(new Item(114, "payload for key 114"));
			FH2.insert(new Item(111, "payload for key 111"));
			FH2.insert(new Item(6, "payload for key 6"));
			FH2.insert(new Item(9, "payload for key 9"));
			FH2.insert(new Item(14, "payload for key 14"));
			FH2.insert(new Item(17, "payload for key 17"));
			FH2.insert(new Item(5, "payload for key 5"));
			FH2.showFH();

			System.out.println("\n\nMelding");
			FH.meldFH(FH2);
			FH.showFH();
		}

		if (exec_deletions) {
			while (FH.size() > 0) {
				System.out.println("\n\nRemoving min element...");
				FH.removeMin();
				FH.showFH();
			}
		}
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//// UnionFind
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	public static void unionFind_example(int uf_type) {
		UnionFind U;

		if (uf_type == 1) {
			U = new quickUnionSlowFind(16);
		} else if (uf_type == 2) {
			U = new quickFindSlowUnion(16);
		} else if (uf_type == 3) {
			U = new weightedUnion(16);
		} else {
			U = new weightedUnionPathCompression(16);
		}

		U.union(0,1); U.showSets();
		U.union(12,13); U.showSets();
		U.union(2,3); U.showSets();
		U.union(5,6); U.showSets();
		U.union(7,8); U.showSets();
		U.union(14,15); U.showSets();
		U.union(9,10); U.showSets();
		U.union(3,5); U.showSets();  
		U.union(0,4); U.showSets();
		U.union(8,10); U.showSets(); 
		U.union(11,12); U.showSets(); 
		U.union(5,9); U.showSets(); 
		U.union(13,14); U.showSets(); 
		U.union(1,9); U.showSets(); 
		U.union(4,15); U.showSets();
	}

	public static void Graph_example(int graph_type) {
		if (graph_type == 1) {
			GraphList G = new GraphList(11, 0);
			G.addEdge(0, 1);
			G.addEdge(0, 4);
			G.addEdge(0, 5);
			G.addEdge(0, 9);
			G.addEdge(1, 2);
			G.addEdge(1, 3);
			G.addEdge(2, 3);
			G.addEdge(2, 10);
			G.addEdge(3, 7);
			G.addEdge(3, 10);
			G.addEdge(4, 5);
			G.addEdge(4, 7);
			G.addEdge(5, 6);
			G.addEdge(6, 7);
			G.addEdge(6, 8);
			G.addEdge(7, 8);

			System.out.println("Graph representation using Adjacency Lists:");
			G.display();

			System.out.println("Depth-First Search (DFS) starting from vertex 0:");
			G.dfs(0);

			System.out.println("Breadth-First Search (BFS) starting from vertex 0:");
			G.reset();
			G.bfs(0);

		} else if (graph_type == 2) {
			GraphMatrix G = new GraphMatrix(11, 0);
			G.addEdge(0, 1);
			G.addEdge(0, 4);
			G.addEdge(0, 5);
			G.addEdge(0, 9);
			G.addEdge(1, 2);
			G.addEdge(1, 3);
			G.addEdge(2, 3);
			G.addEdge(2, 10);
			G.addEdge(3, 7);
			G.addEdge(3, 10);
			G.addEdge(4, 5);
			G.addEdge(4, 7);
			G.addEdge(5, 6);
			G.addEdge(6, 7);
			G.addEdge(6, 8);
			G.addEdge(7, 8);

			System.out.println("Graph representation using Adjacency Matrix:");
			G.display();

			System.out.println("Depth-First Search (DFS) starting from vertex 0:");
			G.dfs(0);

			System.out.println("Breadth-First Search (BFS) starting from vertex 0:");
			G.reset();
			G.bfs(0);
		}
	}

	public static void GraphTopologicalSort_example() {
		// NOT-A-DAG
		GraphList G_NO_DAG = new GraphList(8, 1);
		G_NO_DAG.addEdge(0, 1);
		G_NO_DAG.addEdge(0, 2);
		G_NO_DAG.addEdge(1, 4);
		G_NO_DAG.addEdge(2, 3);
		G_NO_DAG.addEdge(4, 2);
		G_NO_DAG.addEdge(3, 4);
		G_NO_DAG.addEdge(5, 3);
		G_NO_DAG.addEdge(5, 4);
		G_NO_DAG.topologicalSort();

		GraphList G_DAG = new GraphList(8, 1);
		G_DAG.addEdge(0, 1);
		G_DAG.addEdge(0, 2);
		G_DAG.addEdge(1, 4);
		G_DAG.addEdge(2, 3);
		G_DAG.addEdge(2, 4);
		G_DAG.addEdge(4, 3);
		G_DAG.addEdge(5, 3);
		G_DAG.addEdge(5, 4);
		G_DAG.topologicalSort();
	}

    public static void main(String[] args) throws Exception {
		// Java/Java Collections Framework Tutorials
		// JavaTutorial();
		// JcfTutorial();

		// Sorting
		// checkSortingFunctions();

		// Linked Lists
		// checkLinkedLists();
		// SearchNodeList_example();

		// Trees
		// BSTree_example(true);
		// AvlTree_example(true);
		// RedBlackTree_example(true);
		// abTree_example(false);

		// Hashing
		// hashingWithChaining_example(true);
		// hashingWithLinearProbing_example(true);

		// Priority Queues
		// MaxHeap_array_example(true);
		// HeapTree_example();
		// binomialQueue_example(false, true);
		// fibonacciHeap_example(true, true);

		// UnionFind structures
		// unionFind_example(2);

		// Graphs
		// Graph_example(1);
		GraphTopologicalSort_example();
		// System.out.print("OK");
    }
}
