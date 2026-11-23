import java.util.Random;

public class Main {
    public static void main(String[] args) {
        //Random random = new Random(seed);
        System.out.printf("Animal Shelter Simulation");

        ShelterFacade shelter = buildShelter();
        for(int day = 1; day <= 7; day++){
            System.out.println("\nDay " + day);
            shelter.processDay();
            shelter.generateShelterReport();
        }
        for(String arg : args){
            System.out.println(arg);
        }
    }
    private static ShelterFacade buildShelter(){
        AnimalManagement animalManagement = new AnimalManagement();
        StaffManagement staffManagement = new StaffManagement();
        AdoptionMatch adoptionMatch = new AdoptionMatch();
        CareScheduling careScheduling = new CareScheduling();
        MedicalScheduling medicalScheduling = new MedicalScheduling();
        return new ShelterFacade(animalManagement, staffManagement, adoptionMatch, careScheduling, medicalScheduling);
    }
}