package unionFind;

public interface UnionFind {    
    public void union(int k, int l);
    public int find(int x);
    public void showSets();
    public boolean areInSameSet(int p, int q);
}
