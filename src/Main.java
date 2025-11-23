import patient.Patient;
import patient.PatientService;
import item.Item;
import item.ItemService;

public class Main {
    public static void main(String[] args) {
        PatientService a = new PatientService();
        ItemService b = new ItemService();

        a.add(new Patient("kavira",23,"female" ));
        a.add(new Patient("kiremba",29,"male" ));
        a.add(new Patient("laurente",19,"female" ));

        System.out.println("=== PATIENT MANAGEMENT ===");

        System.out.println("\n1. All Patients - mode 'full':");
        a.displayPatient("full");

        System.out.println("\n=== MEDICAL INVENTORY MANAGEMENT ===");

        b.addItem(new Item(101, "Aspirin", "Medication", 5.99, 50));
        b.addItem(new Item(102, "Bandages", "First Aid", 3.49, 200));
        b.addItem(new Item(103, "Thermometer", "Medical Equipment", 15.99, 8));
        b.addItem(new Item(104, "Syringes", "Medical Supplies", 0.99, 500));
        b.addItem(new Item(105, "Antibiotics", "Medication", 25.50, 15));


        System.out.println("\n1. Complete Medical Inventory - mode 'full':");
        b.displayAllItems("full");

        System.out.println("\n8. Medical Item 2 - mode 'full':");
        b.displayItem(2, "full");

        System.out.println("\n9. All Medical Items - mode 'minimal':");
        b.displayAllItems("minimal");
    }
}