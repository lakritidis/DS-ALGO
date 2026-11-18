package hashing;

import items.Item;
import comparator.Comparator;

// Page class used in extendible Hashing
public class page {
	private int nofItems;
	private int b;
	private Item p[]; 
	private int ld;
	private static Comparator c;

	// Constructor #1
	public page(int size, Comparator com) {
		p = new Item[b = size];
		c = com;
		nofItems = 0;
	}

	// Constructor #2
	public page(int size) {
		p = new Item[b = size];
		nofItems = 0;
	}

	public boolean overflow() {
		return nofItems == b;
	}

	public boolean empty() {
		return  nofItems == 0;
	}

	public int getnofItems() {
		return nofItems;
	} 

	public void setnofItems(int s) {
		nofItems = s;
	}

	private int findPositionItem(Object key) {
		if (nofItems == 0) {
			return -1;
		}
		
		for (int j = 0; j < nofItems; j++) {
			if (c.equal(key, p[j].getKey())) {
				return j;
			}
		}
		return -1;
	}

	protected void setItem(int i, Item item) {
		p[i] = item;
	}

	protected Item getItem(int i) {
		return p[i];
	}	

	public int getLocalDepth() {
		return ld;
	}

	protected void setLocalDepth(int i) {
		ld = (i <= b ? i : ld);
	}

	protected void incLocalDepth() {
		ld = (ld + 1 < b ? ld + 1 : ld);
	}	

	protected void decLocalDepth() {
		ld = (ld - 1 >= 0 ? ld - 1 : ld);
	}	

	public Item findItem(Object key) {
		int itemPos = findPositionItem(key);
		if (itemPos < 0) {
			return null;
		}
		return p[itemPos];
	}

	public boolean deleteItem(Object key){
		int itemPos = findPositionItem(key);
		if (itemPos < 0) {
			return false;
		}
		for(; itemPos < nofItems; itemPos++) {
			p[itemPos] = p[itemPos + 1];
		}
		nofItems--;
		return true;
	}

	public boolean insertItem(Item item) {
		int itemPos = findPositionItem(item.getKey());
		if (itemPos >= 0) {
			return false;
		}
		System.out.println(b + "NOF" + nofItems);
		p[nofItems++] = item;
		return true;
	}

	public Item[] emptyPage() {
		Item[] t = p;
		p = null;
		return t;
	}

	public void showPage() {
		for (int i = 0; i < nofItems; i++) {
			System.out.print("<" + p[i].getKey() + ">");
		}
		System.out.println(" LocalDepth:" + ld);
	}
}
