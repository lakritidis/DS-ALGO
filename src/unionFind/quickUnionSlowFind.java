package unionFind;

public class quickUnionSlowFind implements UnionFind {
	protected int[] set;

	public quickUnionSlowFind(int n) {
		set = new int[n]; 
		for (int i = 0; i < n; i++) {
			set[i] = i;
		}
	}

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

	public int find(int x) {
		while (x != set[x]) {
			x = set[x];
		}
		return x;   
	}

	public boolean areInSameSet(int p, int q) {
		return find(p) == find(q);
	}

	public void union(int k, int l) {
		set[find(l)] = find(k);
	}
}
