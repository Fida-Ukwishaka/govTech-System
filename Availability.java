import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;

public class Availability {

    ArrayList<String> centers = new ArrayList<>();
    HashMap<LocalDate, ArrayList<LocalTime>> schedules = new HashMap<>();

    public Availability() {
        centers.add("RBC center");
        centers.add("Kicukiro center");
        centers.add("Musanze center");
        centers.add("Huye center");

        ArrayList<LocalTime> times = new ArrayList<>();
        times.add(LocalTime.of(9, 0));
        times.add(LocalTime.of(10, 0));
        times.add(LocalTime.of(11, 0));

        schedules.put(LocalDate.of(2026, 2, 16), times);
        schedules.put(LocalDate.of(2026, 2, 17), times);
        schedules.put(LocalDate.of(2026, 2, 20), times);
    }
}
