package unionFind;

public class quickFindSlowUnion implements UnionFind {
	protected int[] set;

	public quickFindSlowUnion(int n) {
		set = new int[n];
		for (int i = 0; i < n; i++) {
			set[i] = i;
		}
	}

	public quickFindSlowUnion(int[]a) {
		set = new int[a.length];
		for (int i = 0; i < a.length; i++) {
			set[i] = a[i];
		}
	}

	public void showSets() {
		for (int i = 0; i < set.length; i++) {
			System.out.print(set[i] + " ");
		}
		System.out.println();
	}

	public int find(int x) {
		return set[x];
	}

	public  boolean areInSameSet(int p, int q) {
		return find(p) == find(q);
	}

	public  void union(int p, int q){ 
		int i = find(p), j = find(q);

		for (int k = 0; k < set.length; k++) {
			if (set[k] == j) {
				set[k] = i;
			}
		}
	}
}
