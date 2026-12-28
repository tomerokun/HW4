package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember {

	private final String name;
	private final int age;
	private final int yearsInService;

	protected myAbstractCrewMember(String name, int age, int yearsInService) {
		this.name = name;
		this.age = age;
		this.yearsInService = yearsInService;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public int getAge() {
		return age;
	}

	@Override
	public int getYearsInService() {
		return yearsInService;
	}

	@Override
	public int hashCode() {
		return Objects.hash(name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof CrewMember)) {
			return false;
		}
		CrewMember other = (CrewMember) obj;
		return Objects.equals(name, other.getName());
	}
}
