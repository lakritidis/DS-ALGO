package comparator;

public class strComparator extends Comparator {
	public boolean less(Object i, Object j) {
		String x = (String)i, y = (String)j;
		if (x.compareTo(y) > 0) {
			return false;
		}
		return true;
	}

	public boolean equal(Object i, Object j) {
		String x = (String)i, y = (String)j;
		return x.equals(y);
	}

	// Χρισμοποιείται στις διωνυμικές ουρές
	public boolean greater(Object i, Object j) {
		String x = (String)i, y = (String)j;
		if (x.compareTo(y) > 0) {
			return true;
		}
		return false;
	}
}
