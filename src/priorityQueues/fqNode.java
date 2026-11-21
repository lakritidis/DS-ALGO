package priorityQueues;

import items.Item;
import trees.BTNode;

// Κόμβος ουράς Fibonacci.
// Base class ο κόμβος διωνυμικής ουράς (bqNode), που έχει με τη σειρά του base class τον κόμβο δυαδικού δέντρου (BTNode).
// Ορίζονται νέα μέλη: η τάξη (rank), το flag μαρκαρίσματος (mark) και pointer προς τον προηγούμενο κόμβο (previous).
public class fqNode extends bqNode {
	private int rank;
	private boolean mark;
	private BTNode previous;

	// Constructor
	public fqNode(Item i) {
		super(i);
		rank = 0;
		mark = false;
		previous = this; 
		setRight(this); // Τίθεται δεξί παιδί ο εαυτός του
	}

	// Επιστροφή του προηγούμενου κόμβου
	public fqNode getPrevious() {
		return (fqNode) previous;
	}

	// Ορισμός του προηγούμενου κόμβου
	public void setPrevious(fqNode v) {
		previous = v;
	}	

	// Επιστροφή της τάξης
	public int getRank() {
		return rank;
	}

	// Ορισμός της τάξης
	public void setRank(int i) {
		rank = i;
	}

	// Αύξηση τάξης
	public void incRank() {
		rank++;
	}

	// Μείωση τάξης
	public void decRank() {
		rank--;
	}

	// Επιστροφή της flag μαρκαρίσματος
	public boolean isMarked() {
		return mark;
	}

	// Μαρκάρισμα
	public void mark() {
		mark = true;
	}

	// Ξεμαρκάρισμα
	public void unmark() {
		mark = false;
	}
}
