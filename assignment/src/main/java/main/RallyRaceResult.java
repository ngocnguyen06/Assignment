package main;
import java.util.*;

public class RallyRaceResult implements RaceResult {
    private String raceName;
    private Map<Driver, Integer> positions = new LinkedHashMap<>();
    private static int totalRaces = 0;

    public RallyRaceResult(String name) {
        this.raceName = name;
        totalRaces++;
    }

    public void addPosition(Driver d, int points) {
        positions.put(d, points);
        d.addPoints(points);
    }

    @Override
    public String getRaceName() { return raceName; }
    @Override
    public Map<Driver, Integer> getPositions() { return positions; }
    public static int getTotalRaces() { return totalRaces; }
}