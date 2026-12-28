package il.ac.tau.cs.software1.riddles.first;

import java.lang.reflect.Field;

public class B1 extends A1 {

	@Override
	protected String foo() {
		try {
			Field field = C1.class.getDeclaredField("str");
			field.setAccessible(true);
			return (String) field.get(null);
		} catch (Exception e) {
			return "";
		}
	}
}
