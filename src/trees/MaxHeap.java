package trees;

import comparator.Comparator;
import java.util.NoSuchElementException;

/** Max-heap stored as a complete linked binary tree. */
public class MaxHeap extends LinkedBinaryTree {
    private final Comparator comparator;

    public MaxHeap() {
        this(new Comparator());
    }

    public MaxHeap(Comparator comparator) {
        super();
        if (comparator == null) throw new IllegalArgumentException("Comparator cannot be null");
        this.comparator = comparator;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    /** Find the node at a 1-based heap index using the bits of its index. */
    private BTNode nodeAt(int index) {
        BTNode current = root();
        int bit = Integer.highestOneBit(index) >>> 1;
        while (bit != 0) {
            current = ((index & bit) == 0) ? current.getLeft() : current.getRight();
            bit >>>= 1;
        }
        return current;
    }

    public void insert(Object value) {
        if (value == null) throw new IllegalArgumentException("Null elements are not supported");
        if (isEmpty()) {
            setRoot(new BTNode(value, null, null, null));
            setSize(1);
            return;
        }

        int index = size() + 1;
        BTNode parent = nodeAt(index / 2);
        BTNode added = new BTNode(value, parent, null, null);
        if ((index & 1) == 0) parent.setLeft(added);
        else parent.setRight(added);
        setSize(index);

        while (added.getParent() != null &&
                comparator.greater(added.getElement(), added.getParent().getElement())) {
            exchangeElements(added, added.getParent());
            added = added.getParent();
        }
    }

    public Object peek() {
        if (isEmpty()) throw new NoSuchElementException("Heap is empty");
        return root().getElement();
    }

    public Object remove() {
        if (isEmpty()) throw new NoSuchElementException("Heap is empty");
        Object result = root().getElement();
        if (size() == 1) {
            deleteNode(root());
            return result;
        }

        BTNode last = nodeAt(size());
        exchangeElements(root(), last);
        deleteNode(last);

        BTNode current = root();
        while (true) {
            BTNode best = current;
            if (current.getLeft() != null &&
                    comparator.greater(current.getLeft().getElement(), best.getElement())) {
                best = current.getLeft();
            }
            if (current.getRight() != null &&
                    comparator.greater(current.getRight().getElement(), best.getElement())) {
                best = current.getRight();
            }
            if (best == current) break;
            exchangeElements(current, best);
            current = best;
        }
        return result;
    }
}
