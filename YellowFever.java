import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

public abstract class YellowFever implements GovernmentService, Bookable {

    @Override
    public void serviceNeeded() {
        System.out.println("Welcome to Yellow Fever vaccination service!");
        System.out.println();

    }

    public abstract void details();

    public void Appointments(String names, LocalDate date, LocalTime time) {
        throw new UnsupportedOperationException("Unimplemented method 'Appointments'");
    }

}
