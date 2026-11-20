package priorityQueues;

import items.Item;
import trees.BTNode;

// Κόμβος διωνυμικής ουράς. Base class ο κόμβος δυαδικού δέντρου (BTNode).
// Δεν ορίζουμε νέα μέλη, απλώς προσθέτουμε κάποιες στοιχειώδεις μεθόδους.
public class bqNode extends BTNode {
	// left pointer = first son, right pointer=right sibling
  
	public bqNode(Item i) {
		super(i, null, null, null); 
	}

	// Επιστροφή του αντικειμένου Item
	public Item getItem() {
		return (Item)getElement();
	}

	// Ορισμός του αντικειμένου Item
	public void setItem(Item i) {
		setElement(i);
	}

	// Επιστροφή του κλειδιού του αντικειμένου Item
	public Object getKey() {
		return getItem().getKey();
	}

	// Ορισμός του κλειδιού του αντικειμένου Item
	public void setKey(Object key) {
		getItem().setKey(key);
	}
}