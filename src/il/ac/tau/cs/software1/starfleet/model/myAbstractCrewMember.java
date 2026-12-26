package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

/** 
An abstract base class for all crew members, holding their common fields and methods.
**/
public abstract class myAbstractCrewMember implements CrewMember {

    private int age;
    private int yearsInService;
    private final String name;

    protected myAbstractCrewMember(int age, int yearsInService, String name){
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
	}

    @Override
	public String getName() {
        return this.name;
	}

	@Override
	public int getAge() {
        return this.age;
	}

	@Override
	public int getYearsInService() {
        return this.yearsInService;
	}

    @Override
    public boolean equals(Object other) {
        if( this == other) {return true;}
        else if (!(other instanceof CrewMember)) {return false;}
        else { return Objects.equals(this.getName(), ((CrewMember) other).getName());}
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.getName());
    }
    
}
