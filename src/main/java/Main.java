import java.util.Random;

public class Main {
    public static void main(String[] args) {
        //Random random = new Random(seed);
        System.out.println("Animal Shelter Simulation");

        ShelterFacade shelter = buildShelter();
        int days = 7;
        long seed = 316;
        for(int i = 0; i < args.length; i++){
            switch(args[i]){
                case "--days":
                    days = Integer.parseInt(args[++i]);
                    break;
                    case "--seed":
                        seed = Long.parseLong(args[++i]);
                        break;
                        default:
                            break;
            }
        }
        Simulation simulation = new Simulation(seed);
        simulation.run(days);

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