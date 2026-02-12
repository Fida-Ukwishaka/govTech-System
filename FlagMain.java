import java.util.Scanner;

public class FlagMain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        NationalFlag flag = new NationalFlag("Rwanda", 4453, "Representing the country on National Heroes' Day",
                "Pending");

        flag.serviceNeeded();
        System.out.print("Who is requesting the flag? ");
        String name = sc.nextLine();
        flag.setName(name);

        System.out.print("Servide ID: ");
        int id = sc.nextInt();
        flag.setServiceId(id);
        System.out.print("Reasong for the flag request: ");
        sc.nextLine();

        String reason = sc.nextLine();
        flag.setReason(reason);
        System.out.println();

        System.out.println(flag.toString());
        System.out.println();

        System.out.println("Thank you for chosing us");
        System.out.println();

    }

}
