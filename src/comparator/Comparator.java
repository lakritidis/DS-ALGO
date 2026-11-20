package comparator;

public class Comparator {
//	private static final Integer max = new Integer(100000);
//	private static final Integer min = new Integer(-100000);
	private static final Integer max = 1000000;
	private static final Integer min = -1000000;
	
	public Object max() {
		return max;
	}
	
	public Object min() {
		return min;
	}

	public boolean less(Object i, Object j) {
		return ((Integer)i).intValue() < ((Integer)j).intValue();
	}

	public boolean equal(Object i, Object j ) {
		return ((Integer)i).intValue() == ((Integer) j).intValue();
	}

	// Χρισμοποιείται στις διωνυμικές ουρές
	public boolean greater(Object i, Object j) {
		return ((Integer)i).intValue() > ((Integer)j).intValue();
	}

}

