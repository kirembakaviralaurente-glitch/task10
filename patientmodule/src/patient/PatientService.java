package patient;
import java.util.ArrayList;
import java.util.List;

public class PatientService {
    private List<Patient> patients = new ArrayList<>();

    public void  add(Patient patient){
        patients.add(patient);
    }

    public List<Patient> retrievePatients(){
        return patients;
    }

    public Patient getPatient(int index){
        if(index >= 0 && index < patients.size()){
            return patients.get(index);
        }
        return null;
    }

    public void displayPatient(int index , String mode){
        Patient patient = getPatient(index);
        if(patient == null){
            System.out.println("Patient iS not found" + index);
            return;
        }
        displayonepatient(patient, mode);
    }

    private void displayonepatient(Patient patient, String mode){
       switch(mode.toLowerCase()){
           case "name":
               case "names":
                   System.out.println("name: " + patient.getName());
                   break;
           case "age":
               case "ages":
               System.out.println("age: " + patient.getAge());
               break;
           case "gender":
               case "genders":
                   System.out.println("gender: " + patient.getGender());
                   break;
           case "all":
               case "full":
                   System.out.println("name: " + patient.getName() +
                           " age: " + patient.getAge() + " gender: " + patient.getGender());
                   break;
       }
    }

    public void displayPatient(String mode){
        if(patients.isEmpty()){
            System.out.println("No patients found");
            return;
        }
        for(Patient p : patients){
            displayonepatient(p, mode);
        }
    }
}
