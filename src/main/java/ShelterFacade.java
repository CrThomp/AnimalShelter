/**
 * This class is meant to implement the
 * facade design pattern.
 */

public class ShelterFacade {
    private final AnimalManagement animalManagement;
    private final StaffManagement staffManagement;
    private final AdoptionMatch adoptionMatch;
    private final CareScheduling careScheduling;
    private final MedicalScheduling medicalScheduling;

    public ShelterFacade(AnimalManagement animalManagement,
                         StaffManagement staffManagement,
                         AdoptionMatch adoptionMatch,
                         CareScheduling careScheduling,
                         MedicalScheduling medicalScheduling){
        this.animalManagement = animalManagement;
        this.staffManagement = staffManagement;
        this.adoptionMatch = adoptionMatch;
        this.careScheduling = careScheduling;
        this.medicalScheduling = medicalScheduling;
    }

    public void processDay(){
        careScheduling.performDailyCare();
        medicalScheduling.performMedicalTasks();
        staffManagement.assignTasks();
    }

    public void intakeAnimal(Animal animal){
        animalManagement.addAnimal(animal);
        animal.setAnimalStatus(Animal.AnimalStatus.INTAKE);
        medicalScheduling.scheduleIntakeExam(animal);
    }

    public boolean adoptAnimal(Adopter adopter, Animal animal){
        if(!adoptionMatch.isEligible(adopter, animal)){
            return false;
        }
        if(animal.getAnimalStatus() != Animal.AnimalStatus.AVAILABLE){
            return false;
        }
        animal.setAnimalStatus(Animal.AnimalStatus.ADOPTED);
        animalManagement.removeAnimal(animal);
        return true;
    }

    public void generateShelterReport(){
        System.out.println("Animals: " + animalManagement.getAnimalCount());
        System.out.println("Available: " + animalManagement.getAvailableAnimalCount());
        System.out.println("Staff: " + staffManagement.getStaffCount());
    }

}
