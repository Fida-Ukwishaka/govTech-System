import java.time.LocalDate;
import java.time.LocalTime;

public class VaccineMain {
    public static void main(String[] args) {

        YellowFever yf = new Appointment();
        yf.serviceNeeded();
        yf.details();

        Bookable vaccine = new Appointment();
        vaccine.Appointments("Eliane Carine", LocalDate.now(), LocalTime.now());

        vaccine.Appointments("Jean Pierre", LocalDate.of(2026, 2, 16), LocalTime.of(9, 0));

        vaccine.Appointments("Alice Mukamana", LocalDate.of(2026, 2, 17), LocalTime.of(10, 0));

    }
}
