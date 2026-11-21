package priorityQueues;

import items.Item;
import comparator.Comparator;
import lists.dynamicArray;
import tutorial.MyTraversals;

public class BinomialQueue {
	protected dynamicArray Forest;
	protected int nofItems;
	protected int minPosition;
	protected bqNode minItemNode;
	protected Comparator c;

	public BinomialQueue(Comparator com, int fsize) {
		nofItems = 0;
		minPosition = 0;
		c = com;
		Forest = new dynamicArray(fsize);
	}

	public int size() {
		return nofItems;
	}

	protected int forestLength(){
		return Forest.size();
	}

	protected bqNode getTree(int j) {
		bqNode t = (bqNode)Forest.get(j);
		Forest.set(j, null);
		return t;
	}

	protected bqNode mergeTrees(bqNode v, bqNode w) {
		// Αν το αριστερό παιδί είναι κενό, επιστρέφει το δεξί παιδί
		if (v == null) {
			return w;
		// Αν το δεξί παιδί είναι κενό, επιστρέφει το αριστερό παιδί
		} else if (w == null) {
			return v;
		// Δύο not null παιδιά - Αν το κλειδί του αριστερού είναι μεγαλύτερο του δεξιού
		} else if (c.greater(v.getKey(), w.getKey())) { // Το δεξί (w) γίνεται νέα ρίζα
			v.setRight(w.getLeft()); // Ο αδερφός του v είναι το πρώτο παιδί του w
			v.setParent(w);
			w.setLeft(v); // Ο αριστερός (v) γίνεται το πρώτο παιδί του δεξιου (w)
			return w; 
		} else { // Tο αριστερό (v) γίνεται η νέα ρίζα
			w.setRight(v.getLeft()); // Ο αδερφός του w είναι το πρώτο παιδί του v
			w.setParent(v);
			v.setLeft(w); // Ο δεξιός (w) γίνεται το πρώτο παιδί του αριστερού (v)
			return v;
		}
	}

	public bqNode insert(Item i) { 
		bqNode insNode = new bqNode(i);
		bqNode root = insNode;
		int j = 0;
		if (nofItems == 0) {
			Forest.set(0, minItemNode = insNode);
		} else {
			while (true) {
				if (Forest.get(j) == null) {
					Forest.set(j, root);
					break;
				} else {
					root = mergeTrees(root, (bqNode)Forest.get(j)); 
					Forest.set(j, null);
					j++;
				}
			}
			minItemNode = (c.greater(i.getKey(), minItemNode.getKey()) ? minItemNode : insNode);
		}

		nofItems++;
		for (j = 0, minPosition = 0; j < Forest.size(); j++, minPosition++) {
			if (Forest.get(j) == minItemNode) {
				break;
			}
		}
		return insNode;
	}

	public Item Min() {
		if (nofItems == 0) {
			return null;
		}
		return minItemNode.getItem();
	}

	public Item removeMin() {
		if (nofItems == 0) {
			return null;
		}

		Item max = Min();
		bqNode[] delForest = new bqNode[minPosition];
		bqNode cursor = (bqNode)minItemNode.getLeft();
		bqNode carry = null;

		for (int i = minPosition - 1; i > -1; i--) { 
			delForest[i] = cursor; 
			cursor=(bqNode)cursor.getRight();
			delForest[i].setRight(null);
			delForest[i].setParent(null); 
		}
		Forest.set(minPosition, null);

		cursor = null;
		for (int j = 0; j < minPosition; j++) {
			if ((cursor = (bqNode)Forest.get(j)) == null) {
				if (carry == null) { // 0+1+0
					Forest.set(j, delForest[j]);
					//  if (j >= minPosition-1) break;
				} else { // 0+1+1
					carry = mergeTrees(delForest[j], carry);
				}
			} else {
				if (carry == null) { //1+1+0
					carry = mergeTrees(delForest[j], cursor);
					Forest.set(j, null);
				} else {   //1+1+1
					carry = mergeTrees(carry,delForest[j]);
				}
			}
		}

		if (--nofItems == 0) {
			minItemNode = null;
			minPosition=-1;
		} else {
			Forest.set(minPosition, mergeTrees(carry,(bqNode)Forest.get(minPosition))); //1+0+1
			for (minPosition = 0; Forest.get(minPosition) == null; minPosition++);
			minItemNode = (bqNode)Forest.get(minPosition);
			for (int j = minPosition + 1; j < Forest.size(); j++) {
				if (( (cursor = (bqNode)Forest.get(j)) != null) && (c.greater(minItemNode.getKey(),cursor.getKey()) )) {
					minPosition = j;
					minItemNode = cursor;
				}
			}
		}
		return max;
	}

	/* private bqNode getleftSibling(bqNode v) {
	bpNode s;
	s=(bqNode)v.getParent().getLeft();
	while((bqNode)s.getRight()!=v)
		s=(bqNode)s.getRight();
	return s;
	}*/

	private bqNode promote(bqNode v, Object priority) {
		bqNode p;
		Item pItem, vItem;
		boolean flag = false;

		v.setKey(priority);
		vItem = v.getItem();

		if (c.greater(Min().getKey(), priority)) {
			flag = true;
		}

		while (((p = (bqNode)v.getParent()) != null) && (c.greater(p.getKey(),priority))) {
			pItem = p.getItem();
			p.setItem(vItem);
			v.setItem(pItem);
			v = p;
		}

		if (flag) {
			minItemNode = v;
			for (minPosition = 0; ((bqNode)Forest.get(minPosition)) != v; ++minPosition);
		}
		return v;
	}

	private bqNode demote(bqNode v, Object priority) {
		Item delItem = delete(v); 
		delItem.setKey(priority);
		return insert(delItem);
	}

	public Item delete(bqNode v){
		promote(v, c.min()); 
		return removeMin();
	}

	public bqNode changePriority(bqNode v, Object priority) {
		if (c.equal(v.getKey(), priority)) {
			return v;
		} else if (c.greater(v.getKey(), priority)) {
			return promote(v, priority);
		} else {
			return demote(v, priority);
		}
	}

	public void meldBQ(BinomialQueue Q) {
		int l = ((int)(Math.log(Q.size() + size()) / Math.log(2.0))) + 1;
		bqNode cursor = null, carry = null, cursorQ = null;

		for (int j = 0; j < l; j++) {
			cursorQ = Q.getTree(j);
			cursor = (bqNode)Forest.get(j);

			if (cursorQ == null) {			// X+0+Y
				if (carry == null) ;		// X+0+0
				else {						// X+0+1
					if (cursor == null) {	// 0+0+1
						Forest.set(j, carry);
					} else {				// 1+0+1
						carry = mergeTrees(cursor, carry);
						Forest.set(j, null);
					}
				}
			} else {						// X+1+Y
				if (carry == null) {		// X+1+0
					if (cursor == null) {	// 0+1+0
						Forest.set(j, cursorQ);
					} else {				// 1+1+0
						carry = mergeTrees(cursor, cursorQ);
						Forest.set(j, null);
					}
				} else {					// X+1+1
					carry = mergeTrees(carry, cursorQ);
				}
			}    	
		}

		bqNode t;
		for (minPosition = 0; minPosition < l; minPosition++) {
			if ((minItemNode = (bqNode)Forest.get(minPosition)) != null) {
				break;
			}
		}

		for (int j = minPosition; j < l; j++) {
			if (((t = (bqNode)Forest.get(j)) != null) && (c.greater(minItemNode.getKey(), t.getKey()))) {
				minItemNode = (bqNode)Forest.get(j);
				minPosition = j;
			}
		}
	}

	public void showBQ(){
		for (int j = 0; j < Forest.size(); j++) {
			System.out.println("------------" + j + "------------");
			MyTraversals.euler((bqNode)Forest.get(j));
			System.out.println();
		}

		if (nofItems > 0) {
			System.out.println("MinItem: "+minItemNode.getKey());
		}
	}
}
