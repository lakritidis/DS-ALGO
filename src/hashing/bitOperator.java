package hashing;

// Page class used in extendible Hashing
public class bitOperator {
	private int MASK1;	// all 1 for 5digit long keys to be fixed!!!
	private int MASK2;	// one 1 at position 4 [4..0]
	private int keyLength;
	
	public bitOperator(int l) {
		keyLength = l;
		MASK1 = (1 << l) - 1;
		MASK2 = 1 << (l - 1);
	}

	public int getBits(Object key, int nofbits, int gd) {
		if (nofbits == 0) {
			return 0;//no digits in play
		}
		int mask = (MASK1 << (keyLength - nofbits));
		return (((((Integer)key).intValue() << (keyLength - gd)) & mask) >> (keyLength - nofbits));
	}

	public int getBits(Object key, int nofbits) {
		if (nofbits == 0) {
			return 0;//no digits in play
		}
		int mask = (MASK1 << (keyLength - nofbits));
		return ((((Integer)key).intValue() & mask) >> (keyLength - nofbits));
	}
	public boolean getBit(Object k, int depth) {
		return ((((Integer)k).intValue() & (MASK2 >> (depth - 1))) == 0 ? false : true);
	}
}
