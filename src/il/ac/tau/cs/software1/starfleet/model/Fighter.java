package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A fighter: a small and fast battleship.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Fighter extends myAbstractBattleship {

	private static final int BASE_ANNUAL_MAINTENANCE_COST = 2500;
	private static final int ENGINE_COST_MULTIPLIER = 1000;

	public Fighter(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_ANNUAL_MAINTENANCE_COST
				+ getWeaponsAnnualMaintenanceCost()
				+ (int) (ENGINE_COST_MULTIPLIER * getMaximalSpeed());
	}
}
