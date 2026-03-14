package main;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        Driver ogier = new Driver("Sébastien Ogier", "France", new GravelCar("Toyota", "Yaris", 497));
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", new GravelCar("Toyota", "Yaris", 497));
        Driver tanak = new Driver("Ott Tänak", "Estonia", new GravelCar("Hyundai", "i20", 497));
        Driver neuville = new Driver("Thierry Neuville", "Belgium", new GravelCar("Hyundai", "i20", 497));

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland (Jyväskylä)");
        race1.addPosition(ogier, 25);
        race1.addPosition(tanak, 18);
        race1.addPosition(rovanpera, 15);
        race1.addPosition(neuville, 12);
        manager.recordResult(race1);

        rovanpera.setCar(new AsphaltCar("Toyota", "Yaris", 497));

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally (Monaco)");
        race2.addPosition(rovanpera, 25);
        race2.addPosition(neuville, 18);
        race2.addPosition(ogier, 15);
        race2.addPosition(tanak, 12);
        manager.recordResult(race2);

        List<Driver> sortedDrivers = new ArrayList<>(manager.getDrivers());
        sortedDrivers.sort((d1, d2) -> Integer.compare(d2.getTotalPoints(), d1.getTotalPoints()));
        
        for (int i = 0; i < sortedDrivers.size(); i++) {
            Driver d = sortedDrivers.get(i);
            System.out.printf("%d. %s (%s): %d points\n", (i+1), d.getName(), d.getCountry(), d.getTotalPoints());
        }

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = manager.getLeadingDriver();
        System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + Driver.getTotalDriversCount());
        System.out.println("Total Races: " + RallyRaceResult.getTotalRaces());
        System.out.printf("Average Points Per Driver: %.2f\n", ChampionshipStatistics.calculateAveragePoints());
        System.out.println("Most Successful Country: " + ChampionshipStatistics.getMostSuccessfulCountry());
        System.out.println("Total Championship Points: " + ChampionshipStatistics.calculateTotalPoints());

        System.out.println("\n===== RACE RESULTS =====");
        for (RaceResult res : manager.getResults()) {
            System.out.println("Race: " + res.getRaceName());
            int pos = 1;
            for (Map.Entry<Driver, Integer> entry : res.getPositions().entrySet()) {
                System.out.println("   Position " + pos + ": " + entry.getKey().getName() + " - " + entry.getValue() + " points");
                pos++;
            }
            System.out.println();
        }

        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.printf("Gravel Car Performance: %.1f\n", new GravelCar("Test", "G", 497).calculatePerformance());
        System.out.printf("Asphalt Car Performance: %.1f\n", new AsphaltCar("Test", "A", 497).calculatePerformance());
    }
}