package unionFind;

public class quickFindSlowUnion implements UnionFind {
	protected int[] set;	// Ο βοηθητικός πίνακας για την αντιστοιχία στοιχείου‑συνόλου

	// Constructor 1: Δημιουργεί τα σύνολα {0},...,{n-1}
	public quickFindSlowUnion(int n) {
		set = new int[n];
		for (int i = 0; i < n; i++) {
			set[i] = i;
		}
	}

	// Constructor 2: Δημιουργεί τα σύνολα με βάση τον πίνακα a
	public quickFindSlowUnion(int[]a) {
		set = new int[a.length];
		for (int i = 0; i < a.length; i++) {
			set[i] = a[i];
		}
	}

	// Εμφάνιση των συνόλων
	public void showSets() {
		for (int i = 0; i < set.length; i++) {
			System.out.print(set[i] + " ");
		}
		System.out.println();
	}

	// Αμεση εύρεση
	public int find(int x) {
		return set[x];
	}

	// Εξετάζει εάν τα p, q ανήκουν στο ίδιο σύνολο
	public boolean areInSameSet(int p, int q) {
		return find(p) == find(q);
	}

	// Ενώνει τα σύνολα που περιέχουν τα p, q
	// Aργή ένωση καθώς εξετάζεται όλος ο πίνακας
	public  void union(int p, int q) {
		int i = find(p), j = find(q);

		for (int k = 0; k < set.length; k++) {
			if (set[k] == j) {
				set[k] = i;
			}
		}
	}
}
