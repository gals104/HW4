package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/**
An abstract base class for all battleships, adding shared weapon fields and calculations.
**/
public abstract class myAbstractBattleShip extends myAbstractSpaceship {

    private List<Weapon> weapons;

    protected myAbstractBattleShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
	}

	// The weapons that are installed on the ship
	public List<Weapon> getWeapon() {
        return this.weapons;
	}

    @Override
	public int getFirePower() {
        int firePower = super.getFirePower();
        for (Weapon weapon : this.weapons) {
            firePower += weapon.getFirePower();
        }
        return firePower;
	}

    //return the raw total price of all the weapons (without discounts, etc...)
    protected int getWeaponsMaintenanceCost() {
        int totalCost = 0;
        for (Weapon weapon : this.weapons) {
            totalCost += weapon.getAnnualMaintenanceCost();
        }
        return totalCost;
    }

    @Override
	public String toString() {
        return super.toString() + "\n\tWeaponArray=" + this.getWeapon();
	}

}
