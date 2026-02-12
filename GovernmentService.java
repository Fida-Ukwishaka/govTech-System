public interface GovernmentService {

    public void serviceNeeded();

    default void govServices() {
        System.out.println("Welcome to the government services!");
    }

}