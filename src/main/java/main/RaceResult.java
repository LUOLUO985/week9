package main;
import java.util.Map;

public interface RaceResult {

    void recordResult(Driver driver, int position);

    Map<Integer, Driver> getResults();

    String getRaceName();

}