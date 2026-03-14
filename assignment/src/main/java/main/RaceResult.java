package main;
import java.util.Map;

public interface RaceResult {
    String getRaceName();
    Map<Driver, Integer> getPositions();
}
