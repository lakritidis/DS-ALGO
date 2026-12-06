package graphs;

import items.Item;
import lists.FiFo;
import lists.SNode;

public class GraphMatrix {
	int vertices;	// Το πλήθος των κορυφών του γράφου
	int directed;	// 0 για μη κατευθυνόμενο γράφημα, 1 για κατευθυνόμενο γράφημα

	int pre_order, post_order;	// Μετρητές για την προ-διάταξη και τη μετα-διάταξη
	int [] pre, post, parent;	// Λίστες για την προ-διάταξη, τη μετα-διάταξη και τη λίστα γονέων

	int [][] adj; // Πίνακας γειτνίασης για κάθε κορυφή του γράφου

	// Αρχικοποιεί τη δομή για τις κορυφές που δηλώνει η είσοδος.
	public GraphMatrix(int count, int direction) {
		vertices = count;

		pre_order = post_order = 0;
		pre = new int[count];
		post = new int[count];
		parent = new int[count];

		directed = direction;
		adj = new int[count][count];

		for (int v = 0; v < count; v++) {
			pre[v] = -1;
			post[v] = -1;
			parent[v] = -1;
		}
	}

	// Προσθέτει ακμή μεταξύ κορυφών v και w. Αν το γράφημα είναι μη κατευθυνόμενο, προσθέτει και την αντίστροφη ακμή.
	public void addEdge(int v, int w) {
		adj[v][w] = 1;
		if (directed == 0) {
			adj[w][v] = 1;
		}
	}

	// Διαγράφει ακμή μεταξύ κορυφών v και w. Αν το γράφημα είναι μη κατευθυνόμενο, διαγράφει και την αντίστροφη ακμή.
	public void removeEdge(int v, int w) {
		adj[v][w] = 0;
		if (directed == 0) {
			adj[w][v] = 0;
		}
	}

	// Ανακαλύπτει τις κορυφές του γραφήματος με τη μέθοδο DFS (Depth-First Search).
	public void dfs(int v) {
		// Ενημέρωση της προ-διάταξης και της λίστας pre
		pre_order = pre_order + 1;
		pre[v] = pre_order;

		for (int x = 0; x < vertices; x++) { // για κάθε κορυφή του γραφήματος
			if (adj[v][x] != 0) { // αν υπάρχει η ακμή (v, vertex)
				if (pre[x] == -1) { // και η κορυφή vertex δεν έχει ανακαλυφθεί ακόμα
					dfs(x); // αναδρομική κλήση από την κορυφή αυτή
				}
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

		FiFo q = new FiFo();
		q.enqueue(v);
		q.display();
		while (!q.isEmpty()) {
			int u = (int)q.dequeue();
			q.display();

			for (int x = 0; x < vertices; x++) { // για κάθε κορυφή του γραφήματος
				if (adj[u][x] != 0) { // αν υπάρχει η ακμή (u, vertex)
					if (pre[x] == -1) { // και η κορυφή vertex δεν έχει ανακαλυφθεί ακόμα
						pre_order = pre_order + 1;
						pre[x] = pre_order;
						q.enqueue(x);
						q.display();
					}
				}
			}

			post_order = post_order + 1;
			post[u] = post_order;
			System.out.println("Κορυφή " + u + ", pre = " + pre[u] + ", post = " + post[u]);
		}
	}

	// Εμφανίζει το γράφημα.
	public void display() {
		for (int v = 0; v < vertices; v++) {
			System.out.print("Κορυφή " + v + ": ");
			for (int v1 = 0; v1 < vertices; v1++) {
				if (adj[v][v1] == 1) {
					System.out.print("<" + v1 + "> ");
				}
			}
			System.out.println();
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
