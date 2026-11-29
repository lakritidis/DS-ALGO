package unionFind;

public class weightedUnion implements UnionFind {
	protected int[] set, setSize;

	public weightedUnion(int n) {
		set = new int[n];
		setSize = new int[n];

		for (int i = 0; i < n; i++) {
			set[i] = i;
			setSize[i] = 1;
		}
	}

	public weightedUnion(int[]a) {
		set = new int[a.length];
		setSize = new int[a.length];

		for (int i = 0; i < a.length; i++) {
			set[i] = a[i];
			setSize[i] = 1;
		}
	}

	public void showSets() {
		for(int i=0; i<set.length; i++) {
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

	public  boolean areInSameSet(int k, int l) {
		return find(k) == find(l);
	}

	public void union(int k, int l) {
		int i = find(k), j = find(l);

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
