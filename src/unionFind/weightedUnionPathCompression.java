package unionFind;

public class weightedUnionPathCompression implements UnionFind {
	protected int[] set, setSize;

	// Constructor 1: Δημιουργεί τα σύνολα {0},...,{n-1}
	public weightedUnionPathCompression(int n) {
		set = new int[n];
		setSize = new int[n];

		for (int i = 0; i < n; i++) {
			set[i] = i;
			setSize[i] = 1;
		}
	}

	// Constructor 2: Δημιουργεί τα σύνολα με βάση τον πίνακα a
	public weightedUnionPathCompression(int[]a) {
		set = new int[a.length];
		setSize = new int[a.length];

		for (int i = 0; i < a.length; i++) {
			set[i] = a[i];
			setSize[i] = 1;
		}
	}

	public void showSets() {
		for (int i = 0; i < set.length; i++) {
			System.out.print(set[i] + " ");
		}
		System.out.println();
	}

	public int find(int x) {
		if (x != set[x]) {
			set[x] = find(set[x]); 
		}
		return set[x]; 
	}

	public  boolean areInSameSet(int p, int q) {
		return find(p) == find(q);
	}

	public void union(int p, int q) {
		int i = find(p), j = find(q);
			
		if (i == j) {
			return;
		}

		if (setSize[i] < setSize[j]) {
			set[i] = j;
			setSize[j] += setSize[i];
		} else {
			set[j] = i;
			setSize[i] += setSize[j];
		}
	}
}
