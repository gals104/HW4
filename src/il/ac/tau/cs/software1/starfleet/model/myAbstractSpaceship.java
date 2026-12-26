package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

/** 
An abstract base class for all spaceships, holding their common fields and methods.
 **/
public abstract class myAbstractSpaceship implements Spaceship{

    private final String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;

    private static final int BASE_FIRE_POWER = 10;
    
    protected myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
	}

	@Override
	public String getName() {
        return this.name;
	}

	@Override
	public int getCommissionYear() {
        return this.commissionYear;
	}

	@Override
	public float getMaximalSpeed() {
        return this.maximalSpeed;
	}

	@Override
	public int getFirePower() {
        return BASE_FIRE_POWER;
	}

	@Override
	public Set<? extends CrewMember> getCrewMembers() {
        return this.crewMembers;
	}

	@Override
    public boolean equals(Object other) {
        if( this == other) {return true;}
        else if (!(other instanceof Spaceship)) {return false;}
        else { return Objects.equals(this.getName(), ((Spaceship) other).getName());}
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.getName());
    }

}
