package laba3;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main_laba3_2_0 {
    public static void main(String[] args) {
        Random random = new Random();

        Weather weather;
        Mood morningMood;
        int day = 1;

        do {
            weather = Weather.values()[
                    random.nextInt(Weather.values().length)
            ];
            morningMood = Mood.values()[
                    random.nextInt(Mood.values().length)
            ];

            History.morning(day, weather, morningMood);

            if (weather.isBad()) {
                History.weatherStops(weather);
                History.waitUntilTomorrow();
                day++;
            }
        } while (weather.isBad());

        Countess countess = new Countess("Синьора графиня Старшая");
        Baron baron = new Baron(
                "барон Апельсин",
                180 + random.nextInt(21)
        );
        Servant servant = new Servant(
                "слуга",
                baron.getWeightKg()
        );
        Princess princess = new Princess("принцесса", morningMood);
        Hospital hospital = new Hospital();

        List<Person> people = new ArrayList<>(
                List.of(countess, baron, servant, princess)
        );

        History.clearWeatherDecision();
        countess.observe(baron);

        try {
            Assignment assignment = countess.hire(servant, baron);
            History.assignment(assignment);
            servant.pushBelly(baron, random.nextInt(3) + 1, random);
        } catch (InjuryException injury) {
            History.injury(injury.getMessage());
            hospital.admit(servant);

            Servant replacement = new Servant(
                    "слуга на замену",
                    baron.getWeightKg() + 25
            );
            people.add(replacement);
            History.replacement();

            try {
                Assignment replacementAssignment =
                        countess.hire(replacement, baron);
                History.assignment(replacementAssignment);
                replacement.pushBelly(
                        baron,
                        random.nextInt(3) + 1,
                        random
                );
            } catch (HiringException | InjuryException replacementError) {
                History.failed(replacementError.getMessage());
            }
        } catch (HiringException hiringError) {
            History.failed(hiringError.getMessage());
        }

        if (morningMood == Mood.ANGRY || morningMood == Mood.SAD) {
            baron.comfort(princess);
        }

        baron.travel(weather);

        History.participants();
        for (Person person : people) {
            System.out.println(person);
        }

        History.validationCheckStarted();
        try {
            baron.setWeightKg(-1);
        } catch (IllegalArgumentException invalidWeight) {
            History.invalidWeightRejected();
        }
    }
}