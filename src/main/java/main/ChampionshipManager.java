package main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ChampionshipManager {

    private static ChampionshipManager instance;

    private List<Driver> drivers = new ArrayList<>();
    private List<RaceResult> races = new ArrayList<>();

    private static int totalRaces = 0;

    private ChampionshipManager() {
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRaceResult(RaceResult race) {
        races.add(race);
        totalRaces++;
    }

    public List<Driver> getStandings() {
        drivers.sort(Comparator.comparingInt(Driver::getTotalPoints).reversed());
        return drivers;
    }

    public Driver getLeadingDriver() {
        return getStandings().get(0);
    }

    public static int getTotalRaces() {
        return totalRaces;
    }

    public List<RaceResult> getRaceResults() {
        return races;
    }

    public List<Driver> getDrivers() {
        return drivers;
    }
}