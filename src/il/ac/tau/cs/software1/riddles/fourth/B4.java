package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class B4 implements Iterator<String> {

	private final String[] strings;
	private final int total;
	private int index = 0;

	public B4(String[] strings, int k) {
		this.strings = strings;
		this.total = strings.length * k;
	}

	@Override
	public boolean hasNext() {
		return index < total;
	}

	@Override
	public String next() {
		if (!hasNext()) {
			throw new NoSuchElementException();
		}
		String result = strings[index % strings.length];
		index++;
		return result;
	}
}
