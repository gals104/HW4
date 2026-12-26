package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/*
 * A stealth cruiser: a fighter that also has a cloaking device.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class StealthCruiser extends Fighter {

	private static int numberOfCloakingDevices = 0; //assume is also the number of StealthCruisers

	private static final int COST_PER_CLOAKING_DEVICE = 50;
	
	//DEFAULT WEAPON FIELDS
	private static final String DEFAULT_WEAPON_NAME = "Laser Cannons";
	private static final int DEFAULT_WEAPON_FIREPOWER = 10;
	private static final int DEFAULT_WEAPON_COST = 100;


	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		numberOfCloakingDevices += 1;
	}

	// Creates a stealth cruiser with the standard weapons (see the assignment document)
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers) {
		this(name, commissionYear, maximalSpeed, crewMembers, new ArrayList<Weapon>(
			List.of(new Weapon(DEFAULT_WEAPON_NAME, DEFAULT_WEAPON_FIREPOWER, DEFAULT_WEAPON_COST))));
	}

	@Override
	public int getAnnualMaintenanceCost() {
		int totalCostOfCloakingDevices = numberOfCloakingDevices * COST_PER_CLOAKING_DEVICE;
		int fighterCost = super.getAnnualMaintenanceCost();
		return fighterCost + totalCostOfCloakingDevices;
	}

}
