package priorityQueues;

import java.util.Vector;

import items.Item;
import comparator.Comparator;
import tutorial.MyTraversals;

public class FibonacciHeap {
	protected fqNode minItemNode;
	protected Comparator c;
	protected int nofItems;
	protected int nofTrees;
	
	public FibonacciHeap(Comparator com) {
		nofItems = 0;
		nofTrees = 0;
		minItemNode = null;
		c = com;
	}

	public int size() {
		return nofItems;
	}

	protected int forestSize() {
		return nofTrees;
	}

	public void emptyFH() {
		nofItems = 0;
		nofTrees = 0;
		minItemNode = null;
		c = null;
	}

	protected void insertTree(fqNode t) {
		t.setRight(minItemNode.getRight());
		t.setPrevious(minItemNode);
		minItemNode.setRight(t);
		((fqNode)t.getRight()).setPrevious(t);
		nofTrees++;
	}

	protected fqNode mergeTrees(fqNode v, fqNode w) {
		if (v == null) {
			return w;
		} else if (w == null) {
			return v;
		} else if (c.less(w.getKey(),v.getKey())) { // w  root
			if (w.getLeft() == null) {
				w.setLeft(v);
				v.setPrevious(v);
				v.setRight(v);
			} else {
				fqNode son = (fqNode)w.getLeft();
				son = joinCircular(son, v);
			}
			v.setParent(w);
			w.incRank();
			return w; 

		} else { // v  root
			if (v.getLeft() == null) {
				v.setLeft(w);
				w.setPrevious(w);
				v.setRight(w);
			} else {
				fqNode son = (fqNode)v.getLeft();
				son = joinCircular(son,w);
			}
			w.setParent(v);
			v.incRank();
			return v;
		}
	}

	public fqNode insert(Item i) { 
		fqNode t = new fqNode(i);
		if (nofItems==0) {
			minItemNode = t;
			nofTrees++;
			nofItems++;
			return t;
		} else {
			insertTree(t);
		}
		nofItems++;

		if (c.less(i.getKey(), minItemNode.getKey())) {
			minItemNode=t;
		}
		return t;
	}

	public fqNode joinCircular(fqNode x, fqNode y) {
		if (x==null) {
			return y;
		} else if (y == null) {
			return x; 
		}
		fqNode xend = x.getPrevious(), yend = y.getPrevious();
		x.setPrevious(yend);
		yend.setRight(x);
		xend.setRight(y);
		y.setPrevious(xend);
		return x;
	/* System.out.println("__________________");
		showFH(x); showFH(y); 
		showFH(xend); showFH(yend); 
		System.out.println("__________________");*/
	}

	public void meldFH(FibonacciHeap F) {
		if (F.size() == 0) {
			return;
		}
		fqNode Fstart = F.getMinNode(); 
		nofTrees += F.forestSize();
		nofItems += F.size();
		minItemNode = joinCircular(minItemNode, Fstart);
		if (c.less(Fstart.getKey(), minItemNode.getKey())) {
			minItemNode = Fstart;
		}
	}

	public Item Min(){
		if (nofItems == 0) {
			return null;
		}
		return minItemNode.getItem();
	}

	public fqNode getMinNode(){
		return minItemNode;
	}

	public Item delete(fqNode v) {
		if (v == null) {
			return null;
		}

		if (v == minItemNode) {
			return removeMin();
		}

		nofItems--;
		fqNode parent = (fqNode)v.getParent();
		fqNode child = (fqNode)v.getLeft();
		fqNode cursor;

		if (parent.getLeft() == v) {
			parent.setLeft((v == v.getPrevious() ? null : v.getRight())); //newson
		}

		if (child != null) {
			child.setParent(null);
			cursor=(fqNode)child.getRight();
			while (cursor != child){
				child.setParent(null);
				child = (fqNode)child.getRight();
			}
			minItemNode = joinCircular(minItemNode, (fqNode)v.getLeft());//children are re-inserted
		}

		parent.decRank();
		if (parent.getParent() != null) {//mark, or unmark&cut parent
			if (parent.isMarked()) {
				parent.unmark();
				cut(parent);
			} else {
				parent.mark();
			}
		}
		v.setParent(null);		//remove v
		v.getPrevious().setRight(v.getRight());
		((fqNode)v.getRight()).setPrevious(v.getPrevious());
		v.setLeft(null);
		v.setRight(null);
		v.setPrevious(null);
		return v.getItem();
	}
	
	private fqNode decreaseKey(fqNode v, Object p) {
		v.setKey(p);
		cut(v);
		if (c.less(p, minItemNode.getKey())) {
			minItemNode = v;
		}
		return v;
	}

	private void cut(fqNode v) {
		if (v == null || v.getParent() == null) {
			return;
		}

		fqNode parent = (fqNode)v.getParent();
		if (parent.getLeft() == v) { //nextson
			parent.setLeft((v == v.getPrevious() ? null : v.getRight()));
		}

		((fqNode)v.getRight()).setPrevious(v.getPrevious());
		v.getPrevious().setRight(v.getRight());
		v.setRight(null);
		v.setPrevious(null);
		v.setParent(null);
		parent.decRank();
		if (parent.isMarked()) {
			parent.unmark();
			cut(parent);
		} else {
			parent.mark();
		}
		insertTree(v);   
	}

	// Αφαίρεση ελάχιστου στοιχείου από το Σωρό Fibonacci
	public Item removeMin() {
		if (nofItems == 0) {
			return null;
		}

		Item i = minItemNode.getItem();//min
		if (--nofItems ==0) {
			minItemNode = null;
			return i;
		}

		fqNode cursor;
		fqNode sibling = (fqNode)minItemNode.getRight();
		fqNode child = (fqNode)minItemNode.getLeft();
		fqNode[] A = new fqNode[((int) (Math.log(nofItems) / Math.log(2.0))) + 1];
		int j;
	//	showFH(minItemNode);

		if (sibling != minItemNode) {
			sibling.setPrevious(minItemNode.getPrevious());
			sibling.getPrevious().setRight(sibling);
		} else {
			sibling = null;
		}

		minItemNode.setRight(null);
		minItemNode.setPrevious(null);
		minItemNode.setLeft(null);//minItemNode=null;

		if (child != null) {
			child.setParent(null);
			cursor = (fqNode)child.getRight();
			while (cursor != child) {
				cursor.setParent(null);
				cursor = (fqNode)cursor.getRight();
			} 
			sibling = joinCircular(sibling, child);
		}
		
		cursor = (fqNode)sibling.getRight();
		sibling.setRight(sibling);
		sibling.setPrevious(sibling);
		A[sibling.getRank()] = sibling;

		while (cursor != sibling) {
			int r = cursor.getRank();
			fqNode next = (fqNode)cursor.getRight();
			cursor.setRight(cursor);
			cursor.setPrevious(cursor); 	

			while (A[r] != null) {
				cursor = mergeTrees(A[r], cursor);
				cursor.setRight(cursor);
				cursor.setPrevious(cursor); 
				A[r++] = null;
			}
			A[r] = cursor;
			cursor = next;
		}

		for (j = 0; A[j] == null; j++);
		minItemNode = A[j++];
	
		for (; j < A.length; j++) {
			if (A[j] != null) {
				insertTree(A[j]);
				if (c.less(A[j].getKey(), minItemNode.getKey())) {
					minItemNode = A[j];
				}
				A[j] = null;
			}
		}
		return i;
	}

	public fqNode changePriority(fqNode v, Object priority) {
		if (c.equal(v.getKey(), priority)) {
			return v;
		} else if (c.less(v.getKey(), priority)) {
			Item i = delete(v);
			i.setKey(priority);
			return insert(i);
		} else {
			return decreaseKey(v,priority);
		}
	}


	public void showFH (fqNode v) {
		fqNode cursor = v;
		Vector<fqNode> A = new Vector<fqNode>(nofItems);	
		System.out.println("-------LLLLLL-----------");

		for (int j = 0; j < nofItems; j++) {
			boolean stop = false;
			for(int i = 0; i < A.size(); i++) {
				if (((fqNode)A.get(i)) == cursor) {
					stop = true;
				}
			}

			if (stop) {
				cursor = (fqNode)cursor.getRight();
				continue;
			}
			System.out.println("----------RE");
			System.out.print("(");
			MyTraversals.eulerC(cursor.getLeft(), (Vector)A);
			System.out.println("" + cursor.getKey() + ":" + cursor.getRank() + ")"); 
			A.addElement(cursor);
			cursor=(fqNode)cursor.getRight();
		}
	}

	public void showFH() {
		fqNode cursor = minItemNode;
		Vector<fqNode> A = new Vector<fqNode>(nofItems);

		if (nofItems == 0) {
			System.out.println("------------------------");
			System.out.println("Empty\n-----------------------");
		}

		for (int j = 0; j < nofItems; j++) {
			boolean stop=false;
			for(int i = 0; i < A.size(); i++) {
				if (((fqNode)A.get(i)) == cursor) {
					stop = true;
				}
			}

			if (stop) {
				cursor = (fqNode)cursor.getRight();
				continue;
			}

			System.out.println("------------------------");
			System.out.print("(");
			MyTraversals.eulerC(cursor.getLeft(), (Vector)A);
			System.out.println("" + cursor.getKey() + ":" + cursor.getRank() + ")"); 
			A.addElement(cursor);
			cursor = (fqNode)cursor.getRight();
		}
		if (nofItems > 0) {
			System.out.println("Min Item: " + minItemNode.getKey());
		}
	}

}
