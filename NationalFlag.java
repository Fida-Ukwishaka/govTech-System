import java.util.Date;
import java.time.LocalDate;
import java.time.LocalTime;

public class NationalFlag implements GovernmentService {

    private String name;
    private int serviceId;
    private String reason;
    private String status;

    public NationalFlag(String name, int serviceId, String reason, String status) {
        this.name = name;
        this.serviceId = serviceId;
        this.reason = reason;
        this.status = "Pending";
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public int getServiceId() {
        return serviceId;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public void serviceNeeded() {
        System.out.println("Welcome to the National Flag service!");
        System.out.println("\u26A0 The flags are to be used only internally!");
    }

    @Override
    public String toString() {
        return "Flag Name: " + name + "\nService ID: " + serviceId + "\nReason: " + reason + "\nStatus: " + status;
    }

}
