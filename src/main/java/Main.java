
public class Main {
    public static void main(String[] args) {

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
}