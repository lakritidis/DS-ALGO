package unionFind;

public class quickUnionSlowFind implements UnionFind {
	protected int[] set;

	// Constructor 1: Δημιουργεί τα σύνολα {0},...,{n-1}
	public quickUnionSlowFind(int n) {
		set = new int[n]; 
		for (int i = 0; i < n; i++) {
			set[i] = i;
		}
	}

	// Constructor 2: Δημιουργεί τα σύνολα με βάση τον πίνακα a
	public quickUnionSlowFind(int[]a) {
		set = new int[a.length]; 
		for (int i = 0; i < a.length; i++) {
			set[i] = a[i];
		}
	}

	public void showSets() {
		for(int i = 0; i < set.length; i++) {
			System.out.print(set[i] + " ");
		}
		System.out.println();
	}

	// Αργή εύρεση ‑ανεβαίνουμε προς τα επάνω μέχρι να βρούμε την ρίζα
	public int find(int x) {
		while (x != set[x]) {
			x = set[x];
		}
		return x;   
	}

	// Εξετάζει εάν τα p, q ανήκουν στο ίδιο σύνολο
	public boolean areInSameSet(int p, int q) {
		return find(p) == find(q);
	}

	// Ενώνει τα σύνολα που περιέχουν τα p, q
	// Γρήγορη ένωση καθώς αλλάζει μόνο η ρίζα του ενός συνόλου ώστε να δείχνει στη ρίζα του άλλου συνόλου
	public void union(int k, int l) {
		set[find(l)] = find(k);
	}
}
