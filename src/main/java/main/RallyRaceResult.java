package main;
import java.util.HashMap;
import java.util.Map;

public class RallyRaceResult implements RaceResult {

    private String raceName;
    private Map<Integer, Driver> results = new HashMap<>();

    public RallyRaceResult(String raceName) {
        this.raceName = raceName;
    }

    @Override
    public void recordResult(Driver driver, int position) {

        results.put(position, driver);

        int points = 0;

        switch (position) {
            case 1:
                points = 25;
                break;
            case 2:
                points = 18;
                break;
            case 3:
                points = 15;
                break;
            case 4:
                points = 12;
                break;
        }

        driver.addPoints(points);
    }

    @Override
    public Map<Integer, Driver> getResults() {
        return results;
    }

    @Override
    public String getRaceName() {
        return raceName;
    }
}