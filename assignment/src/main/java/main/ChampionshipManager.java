package main;
import java.util.*;

public class ChampionshipManager {
    private static ChampionshipManager instance;
    private List<Driver> drivers = new ArrayList<>();
    private List<RaceResult> results = new ArrayList<>();

    private ChampionshipManager() {}

    public static ChampionshipManager getInstance() {
        if (instance == null) instance = new ChampionshipManager();
        return instance;
    }

    public void registerDriver(Driver d) { drivers.add(d); }
    public void recordResult(RaceResult result) { results.add(result); }
    public List<Driver> getDrivers() { return drivers; }
    public List<RaceResult> getResults() { return results; }

    public Driver getLeadingDriver() {
        return drivers.stream()
            .max(Comparator.comparingInt(Driver::getTotalPoints))
            .orElse(null);
    }
}