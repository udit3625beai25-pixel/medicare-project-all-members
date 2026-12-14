
package medicare;

public class PatientMenu {

    private final InputHelper in;
    private final PatientService service;

    public PatientMenu(InputHelper i, PatientService s) {
        in = i;
        service = s;
    }

    public void show() {

        while (true) {

            ConsolePrinter.title("PATIENT MANAGEMENT");

            System.out.println("1. Register patient");
            System.out.println("2. View all patients");
            System.out.println("3. Search patient");
            System.out.println("0. Back");

            int c = in.readInt("Choose: ");

            try {

                if (c == 0) {
                    return;
                }

                else if (c == 1) {

                    Patient p = service.register(
                            in.read("Name: "),
                            in.read("Phone: "),
                            in.readInt("Age: "),
                            in.read("Gender: "),
                            in.read("Illness/reason: ")
                    );

                    ConsolePrinter.success("Registered. Patient ID: " + p.getId());
                }

                else if (c == 2) {

                    for (Patient p : service.all()) {
                        System.out.println(p);
                    }

                    if (service.all().isEmpty()) {
                        System.out.println("No patients yet.");
                    }
                }

                else if (c == 3) {
                    System.out.println(service.find(in.read("Patient ID: ")));
                }

                else {
                    System.out.println("Invalid choice.");
                }

            } catch (RuntimeException e) {
                ConsolePrinter.error(e.getMessage());
            }
        }
    }
}
