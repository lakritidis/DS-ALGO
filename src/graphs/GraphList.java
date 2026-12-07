package graphs;

import comparator.Comparator;

import lists.SearchNodeList;
import lists.SNode;
import items.Item;
import lists.FiFo;

public class GraphList {
	int vertices;	// Το πλήθος των κορυφών του γράφου
	int directed;	// 0 για μη κατευθυνόμενο γράφημα, 1 για κατευθυνόμενο γράφημα

	int pre_order, post_order;	// Μετρητές για την προ-διάταξη και τη μετα-διάταξη
	int [] pre, post, parent;	// Λίστες για την προ-διάταξη, τη μετα-διάταξη και τη λίστα γονέων

	SearchNodeList [] adj; // Λίστα γειτνίασης για κάθε κορυφή του γράφου

	// Αρχικοποιεί τη δομή για τις κορυφές που δηλώνει η είσοδος.
	public GraphList(int count, int direction) {
		vertices = count;

		pre_order = post_order = 0;
		pre = new int[count];
		post = new int[count];
		parent = new int[count];

		directed = direction;
		adj = new SearchNodeList[count];

		for (int v = 0; v < count; v++) {
			adj[v] = new SearchNodeList(new Comparator());
			pre[v] = -1;
			post[v] = -1;
			parent[v] = -1;
		}
	}

	// Προσθέτει ακμή μεταξύ κορυφών v και w. Αν το γράφημα είναι μη κατευθυνόμενο, προσθέτει και την αντίστροφη ακμή.
	public void addEdge(int v, int w) {
		adj[v].insertItem(new Item(w, null));
		if (directed == 0) {
			adj[w].insertItem(new Item(v, null));
		}
	}

	// Διαγράφει ακμή μεταξύ κορυφών v και w. Αν το γράφημα είναι μη κατευθυνόμενο, διαγράφει και την αντίστροφη ακμή.
	public void removeEdge(int v, int w) {
		adj[v].deleteItem(w);
		if (directed == 0) {
			adj[w].deleteItem(v);
		}
	}

	// Ανακαλύπτει τις κορυφές του γραφήματος με τη μέθοδο DFS (Depth-First Search).
	public void dfs(int v) {
		// Ενημέρωση της προ-διάταξης και της λίστας pre
		pre_order = pre_order + 1;
		pre[v] = pre_order;
//		System.out.println("Κορυφή " + v + ", pre = " + pre[v]);

		// Όσο υπάρχει ακμή (v, x) και η κορυφή x δεν έχει ανακαλυφθεί ακόμα, κάνε αναδρομική κλήση dfs(x)
		for (SNode x = adj[v].getHead(); x != null; x = x.getNext()) {
			int xKey = (int)((Item)x.getElement()).getKey();

			// αν η κορυφή x δεν έχει ανακαλυφθεί ακόμα 
  			if (pre[xKey] == -1) {
     			dfs(xKey);
			}
		}

		// Ενημέρωση της μετα-διάταξης και της λίστας post
		post_order = post_order + 1;
		post[v] = post_order;
		System.out.println("Κορυφή " + v + ", pre = " + pre[v] + ", post = " + post[v]);
	}

	// Ανακαλύπτει τις κορυφές του γραφήματος με τη μέθοδο BFS (Breadth-First Search).
	public void bfs(int v) {
		// Ενημέρωση της προ-διάταξης και της λίστας pre
		pre_order = pre_order + 1;
		pre[v] = pre_order;

		// FiFo που διατηρεί όλες τις γειτονικές ανεξέταστες κορυφές κάθε εξετασμένης κορυφής
		FiFo q = new FiFo();
		q.enqueue(v);
		q.display();
		while (!q.isEmpty()) {
			int u = (int)q.dequeue();
			q.display();

			for (SNode x = adj[u].getHead(); x != null; x = x.getNext()) {
				int xKey = (int)((Item)x.getElement()).getKey();
				if (pre[xKey] == -1) {
					pre_order = pre_order + 1;
					pre[xKey] = pre_order;
					q.enqueue(xKey);
					q.display();
				}
			}

			post_order = post_order + 1;
			post[u] = post_order;
			System.out.println("Κορυφή " + u + ", pre = " + pre[u] + ", post = " + post[u]);
		}
	}

	public void topologicalSort() {
		int v;
		int [] aux = new int[vertices]; // βοηθητικός πίνακας με τους βαθμούς εισόδου των κορυφών
		int [] order = new int[vertices]; // πίνακας με τη διάταξη των κορυφών
		for (v = 0; v < vertices; v++) { // αρχικοποίηση
			aux[v] = 0;
			order[v] = -1;
		}

		for (v = 0; v < vertices; v++) { // υπολογισμός βαθμού εισόδου κορυφών
			for (SNode x = adj[v].getHead(); x != null; x = x.getNext()) {
				int xKey = (int)((Item)x.getElement()).getKey();
				aux[xKey]++;
			}
		}

		FiFo q = new FiFo(); 
		for (v = 0; v < vertices; v++) {
			if (aux[v] == 0) {
				System.out.println("Κορυφή " + v + " είναι πηγή");
				q.enqueue(v); // αν ο βαθμός εισόδου είναι 0, έγινε πηγή
			}
		}

		for (int i = 0; !q.isEmpty(); i++) {
			order[i] = (v = (int)q.dequeue()); // αφαίρεση της επόμενης πηγής
			System.out.println("Αφαίρεση Πηγής-Κορυφής: " + v + " από το γράφημα");
			for (SNode x = adj[v].getHead(); x != null; x = x.getNext()) {
				int xKey = (int)((Item)x.getElement()).getKey();
				--aux[xKey];			// ενημέρωση των βαθμών εισόδου των γειτονικών κορυφών
				if (aux[xKey] == 0) {	// αν κάποια γειτονική κορυφή έχει βαθμό εισόδου 0 την προσθέτουμε στην ουρά
					System.out.println("Κορυφή " + xKey + " είναι πηγή");
					q.enqueue(xKey); 
				}
			}
		}

		for (v = 0; v < vertices; v++) {
			if (order[v] == -1) {
				System.out.println("Το γράφημα δεν είναι DAG");
				return;
			}
		}
	}

	// Εμφανίζει το γράφημα.
	public void display() {
		for (int v = 0; v < vertices; v++) {
			System.out.print("Κορυφή " + v + ": ");
			adj[v].showRecords();
		}
	}

	public void reset() {
		for (int v = 0; v < vertices; v++) {
			pre[v] = -1;
			post[v] = -1;
			parent[v] = -1;
		}
		pre_order = post_order = 0;
	}
}
