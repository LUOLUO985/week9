package main;

public class Main {

    public static void main(String[] args) {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar gravelCar = new GravelCar("Toyota", "GR Yaris", 380);
        RallyCar asphaltCar = new AsphaltCar("Hyundai", "i20 N", 390);

        Driver ogier = new Driver("Sebastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanpera", "Finland", gravelCar);
        Driver tanak = new Driver("Ott Tanak", "Estonia", asphaltCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland");

        race1.recordResult(ogier, 1);
        race1.recordResult(tanak, 2);
        race1.recordResult(rovanpera, 3);
        race1.recordResult(neuville, 4);

        manager.addRaceResult(race1);

        rovanpera.setCar(asphaltCar);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally");

        race2.recordResult(rovanpera, 1);
        race2.recordResult(neuville, 2);
        race2.recordResult(ogier, 3);
        race2.recordResult(tanak, 4);

        manager.addRaceResult(race2);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");

        int pos = 1;
        for (Driver d : manager.getStandings()) {

            System.out.println(
                    pos++ + ". " +
                            d.getName() +
                            " (" + d.getCountry() + "): " +
                            d.getTotalPoints() + " points"
            );
        }

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");

        Driver leader = manager.getLeadingDriver();

        System.out.println(
                leader.getName() + " with " + leader.getTotalPoints() + " points"
        );

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");

        System.out.println("Total Drivers: " + Driver.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipManager.getTotalRaces());
        System.out.println("Average Points Per Driver: " +
                ChampionshipStatistics.averagePoints(manager.getDrivers()));
        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.mostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " +
                ChampionshipStatistics.totalChampionshipPoints(manager.getDrivers()));

        System.out.println("\n===== RACE RESULTS =====");

        for (RaceResult race : manager.getRaceResults()) {

            System.out.println("Race: " + race.getRaceName());

            for (Integer position : race.getResults().keySet()) {

                Driver d = race.getResults().get(position);

                System.out.println(
                        "Position " + position +
                                ": " + d.getName()
                );
            }

            System.out.println();
        }

        System.out.println("===== CAR PERFORMANCE RATINGS =====");

        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar.calculatePerformance());
    }
}