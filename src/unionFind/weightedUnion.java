package unionFind;

public class weightedUnion implements UnionFind {
	protected int[] set, setSize;

	// Constructor 1: Δημιουργεί τα σύνολα {0},...,{n-1}
	public weightedUnion(int n) {
		set = new int[n];
		setSize = new int[n];

		for (int i = 0; i < n; i++) {
			set[i] = i;
			setSize[i] = 1;
		}
	}

	// Constructor 2: Δημιουργεί τα σύνολα με βάση τον πίνακα a
	public weightedUnion(int[] a) {
		set = new int[a.length];
		setSize = new int[a.length];

		for (int i = 0; i < a.length; i++) {
			set[i] = a[i];
			setSize[i] = 1;
		}
	}

	public void showSets() {
		for(int i = 0; i < set.length; i++) {
			System.out.print(set[i] + " ");
		}
		System.out.println();
	}

	public int find(int x) {
		while (x != set[x]) {
			x = set[x];
		}
		return x; 
	}

	public boolean areInSameSet(int k, int l) {
		return find(k) == find(l);
	}

	public void union(int k, int l) {
		int i = find(k);
		int j = find(l);

		if (i == j) {
			return;
		}

		if (setSize[i] < setSize[j]) {	// Το πρώτο σύνολο είναι ελαφρύτερο από το δεύτερο,
			set[i] = j;					// οπότε κρεμάται στο δεύτερο.
			setSize[j] += setSize[i];	// ενημέρωση του μεγέθους του δεύτερου συνόλου.
		} else {						// Το δεύτερο σύνολο είναι ελαφρύτερο από το πρώτο,
			set[j] = i;					// οπότε κρεμάται στο πρώτο.
			setSize[i] += setSize[j];	// ενημέρωση του μεγέθους του πρώτου συνόλου.
		}
	}
}
