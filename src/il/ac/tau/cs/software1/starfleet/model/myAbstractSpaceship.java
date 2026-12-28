package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {

	private static final int BASE_FIRE_POWER = 10;

	private final String name;
	private final int commissionYear;
	private final float maximalSpeed;
	private final Set<? extends CrewMember> crewMembers;

	protected myAbstractSpaceship(String name, int commissionYear, float maximalSpeed,
			Set<? extends CrewMember> crewMembers) {
		this.name = name;
		this.commissionYear = commissionYear;
		this.maximalSpeed = maximalSpeed;
		this.crewMembers = crewMembers;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public int getCommissionYear() {
		return commissionYear;
	}

	@Override
	public float getMaximalSpeed() {
		return maximalSpeed;
	}

	@Override
	public int getFirePower() {
		return BASE_FIRE_POWER;
	}

	@Override
	public Set<? extends CrewMember> getCrewMembers() {
		return crewMembers;
	}
	@Override
	public boolean equals(Object other) {
		if (this == other) return true;
		if (!(other instanceof myAbstractSpaceship)) return false;
		myAbstractSpaceship that = (myAbstractSpaceship) other;
		return this.name.equals(that.name);
	}

	@Override
	public int hashCode() {
		return name.hashCode();
	}

	@Override
	public String toString() {
		return getClass().getSimpleName()
				+ "\n\tName=" + getName()
				+ "\n\tCommissionYear=" + getCommissionYear()
				+ "\n\tMaximalSpeed=" + getMaximalSpeed()
				+ "\n\tFirePower=" + getFirePower()
				+ "\n\tCrewMembers=" + crewMembers.size()
				+ "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
	}
}
