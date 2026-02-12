import java.time.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Appointment extends YellowFever {

    Scanner inputs = new Scanner(System.in);

    Availability availability = new Availability();

    ArrayList<String> bookedAppointments = new ArrayList<>();

    @Override
    public void details() {
        System.out.print("Full names: ");
        String names = inputs.nextLine();
        System.out.println();
        System.out.println("\n 1. Rwandan");
        System.out.println(" 2. Foreigner");
        int nationality = inputs.nextInt();
        inputs.nextLine();
        switch (nationality) {
            case 1:
                System.out.print("ID number: ");
                String idNumber = inputs.nextLine();
                do {
                    System.out.println("ID must be 16 digits. Enter the correct ID number:  ");
                    idNumber = inputs.nextLine();
                } while (idNumber.length() != 16);
                break;
            case 2:
                System.out.print("Passport number: ");
                String passportNumber = inputs.nextLine();
                do {
                    System.out.println(
                            "Passport number must be at least 8 characters. Enter the correct passport number; ");
                    passportNumber = inputs.nextLine();
                } while (passportNumber.length() < 8);
                break;
            default:
                System.out.println("Invalid selection;");
                break;
        }

        boolean booked = false;

        do {
            System.out.println("select a date: ");// put slashes in between, Year Month Day Format
            LocalDate date = LocalDate.parse(inputs.nextLine());
            if (availability.schedules.containsKey(date)) {
                System.out.print("Select a time: ");// use two digits for hours and minutse separated by colon, for
                                                    // example 09:00
                LocalTime time = LocalTime.parse(inputs.nextLine());
                if (availability.schedules.get(date).contains(time)) {
                    System.out.print("Select a center: ");
                    String center = inputs.nextLine();
                    if (availability.centers.contains(center.toLowerCase())) {
                        break;
                    } else {
                        System.out.println("Invalid center selection.");
                    }
                } else {
                    System.out.println("Invalid time slot selection.");
                }
            } else {
                System.out.println("No available slots for the selected date.");
            }
            booked = true;
        } while (!booked);
        System.out.println();
        System.out.println("Information recorded Successfully!");
        Appointments(names, null, null);
        System.out.println();

    }

    @Override
    public void Appointments(String names, LocalDate date, LocalTime time) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("Appointmentsmade.txt", true));
            writer.write("Name: " + names + " Date: " + date + " Time: " + time);
            writer.newLine();
            writer.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
