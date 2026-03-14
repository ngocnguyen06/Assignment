package main;
import java.util.*;

public class ChampionshipStatistics {
    public static double calculateAveragePoints() {
        int total = calculateTotalPoints();
        return (double) total / Driver.getTotalDriversCount();
    }

    public static int calculateTotalPoints() {
        return ChampionshipManager.getInstance().getDrivers().stream()
            .mapToInt(Driver::getTotalPoints).sum();
    }

    public static String getMostSuccessfulCountry() {
        return ChampionshipManager.getInstance().getDrivers().stream()
            .collect(java.util.stream.Collectors.groupingBy(Driver::getCountry, 
                     java.util.stream.Collectors.summingInt(Driver::getTotalPoints)))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey).orElse("N/A");
    }
}