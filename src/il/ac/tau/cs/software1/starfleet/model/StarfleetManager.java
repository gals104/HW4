package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> ships = new ArrayList<>(fleet);
		Collections.sort(ships, new ShipComparator());

		List<String> description = new ArrayList<>();
		for (Spaceship ship: ships){
			description.add(ship.toString());
		}
		return description;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> instancePerType = new HashMap<>();
		for (Spaceship ship: fleet){
			String shipType = ship.getClass().getSimpleName();
			if (instancePerType.containsKey(shipType)) {
				instancePerType.put(shipType, instancePerType.get(shipType) + 1);
			} 
			else {
				instancePerType.put(shipType, 1);
			}
		}
		return instancePerType;
	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int totalCost = 0;
		for (Spaceship ship: fleet){
			totalCost += ship.getAnnualMaintenanceCost();
		}
		return totalCost;
	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> weaponNames = new HashSet<String>();
		for (Spaceship ship: fleet){
			if (ship instanceof myAbstractBattleShip){
				for(Weapon weapon : ((myAbstractBattleShip) ship).getWeapon()){
					weaponNames.add(weapon.getName());
				}
			}
		}
		return weaponNames;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> topOfficers = new HashMap<>();
		for (Spaceship ship : fleet){
			Officer shipTopOfficer = null;
			OfficerRank highestRank = null;
			for (CrewMember crewMember : ship.getCrewMembers()){
				if (crewMember instanceof Officer){
					OfficerRank rank = ((Officer) crewMember).getRank();
					if (shipTopOfficer == null){
						shipTopOfficer = (Officer) crewMember;
						highestRank = rank;
					}
					else if (rank.compareTo(highestRank) > 0){
						shipTopOfficer = (Officer) crewMember;
						highestRank = rank;
					}
				}
			}
			if (shipTopOfficer != null) {topOfficers.put(shipTopOfficer, ship);}
		}
		return topOfficers;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> rankCounts = new HashMap<>();

		for (Spaceship ship : fleet){
			for (CrewMember crewMember : ship.getCrewMembers()){
				if (crewMember instanceof Officer){
					OfficerRank rank = ((Officer) crewMember).getRank();
					if (rankCounts.containsKey(rank)) {
						rankCounts.put(rank, rankCounts.get(rank) + 1);
					} 
					else {
						rankCounts.put(rank, 1);
					}
			    }
			}
		}

		List<Map.Entry<OfficerRank, Integer>> officerRankList = new ArrayList<>(rankCounts.entrySet());
		Collections.sort(officerRankList, new RankPopularityComparator());
		return officerRankList;
	}

	/*
	 * a class that creates special way to compare ships:
	 * descending order by fire power, and then in descending order by 
	 * commission year, and finally in ascending order by name
	 */
	private static class ShipComparator implements Comparator<Spaceship> {
		
		@Override
		public int compare(Spaceship s1, Spaceship s2) {
			int firePowerBalance = Integer.compare(s2.getFirePower(), s1.getFirePower());
			if (firePowerBalance != 0) {return firePowerBalance;}
			
			int commissionYearBalance = Integer.compare(s2.getCommissionYear(), s1.getCommissionYear());
			if (commissionYearBalance != 0) {return commissionYearBalance;}
			
			return s1.getName().compareTo(s2.getName());
		}
	}


	/*
	 * a class that creates special way to compare ships:
	 * descending order by fire power, and then in descending order by 
	 * commission year, and finally in ascending order by name
	 */
	private static class RankPopularityComparator implements Comparator<Map.Entry<OfficerRank, Integer>> {
		
		@Override
		public int compare(Map.Entry<OfficerRank, Integer> rankEntry1 , Map.Entry<OfficerRank, Integer> rankEntry2) {
			int countCompare = Integer.compare(rankEntry1.getValue(), rankEntry2.getValue());
			if (countCompare != 0) {
				return countCompare;
			}
			return rankEntry1.getKey().compareTo(rankEntry2.getKey());
		}
	}
	
}
