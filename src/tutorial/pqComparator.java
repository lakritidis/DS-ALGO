package tutorial;

import java.util.*;

// Μεγαλύτερη προτεραιότητα στο αλφαριθμητικό με το μικρότερο μήκος
public class pqComparator implements Comparator<String> {
	@Override
	public int compare(String x, String y) {
		return x.length() - y.length();
	}
}
