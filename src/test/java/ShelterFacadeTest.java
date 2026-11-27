
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
public class ShelterFacadeTest {

    private ShelterFacade createFacade(){
        AnimalManagement animalManagement = new AnimalManagement();
        StaffManagement staffManagement = new StaffManagement();
        AdoptionMatch adoptionMatch = new AdoptionMatch();
        CareScheduling careScheduling = new CareScheduling();
        MedicalScheduling medicalScheduling = new MedicalScheduling();
        return new ShelterFacade(animalManagement,staffManagement,adoptionMatch,careScheduling,medicalScheduling);
    }

    /**
     * This test will determine the shelterFacade
     * design pattern works and allows the
     * successful adoption of an eligible
     * adoption between adopter and animal
     */
    @Test
    void testEligibleAdoptionSuceeds(){
        ShelterFacade shelter = createFacade();
        Animal animal = new Animal(1, "Dog", 2, "Healthy",
                Animal.AnimalStatus.AVAILABLE, "Fido");
        Adopter adopter = new Adopter("1", "John", "Dog", 1, 5);

        boolean result = shelter.adoptAnimal(adopter, animal);
        assertTrue(result);
        assertEquals(Animal.AnimalStatus.ADOPTED, animal.getAnimalStatus());
    }

    /**
     * This test will determine the event
     * an eligible adoption fails
     */
    @Test
    void testEligibleAdoptionFails(){
        ShelterFacade shelter = createFacade();
        Animal animal = new Animal(1, "Dog", 11, "Healthy",
                Animal.AnimalStatus.AVAILABLE, "Fido");
        Adopter adopter = new Adopter("1", "John", "Dog", 1, 5);
        boolean result = shelter.adoptAnimal(adopter, animal);
        assertFalse(result);
        assertEquals(Animal.AnimalStatus.AVAILABLE, animal.getAnimalStatus());
    }

    @Test
    void adoptionThroughFacadeNotifiesObservers(){
        Animal animal = new Animal(1, "Dog", 3, "Healthy",
                Animal.AnimalStatus.AVAILABLE, "Fido");
        Adopter adopter = new Adopter("1", "John",
                "Dog", 1, 5);
        TestObserver staffNotification = new TestObserver();
        animal.addObserver(staffNotification);
        AnimalManagement animalManagement = new AnimalManagement();
        StaffManagement staffManagement = new StaffManagement();
        AdoptionMatch adoptionMatch = new AdoptionMatch();
        CareScheduling careScheduling = new CareScheduling();
        MedicalScheduling medicalScheduling = new MedicalScheduling();
        ShelterFacade shelter = new ShelterFacade(animalManagement, staffManagement, adoptionMatch,
                careScheduling, medicalScheduling);
        animalManagement.addAnimal(animal);
        shelter.adoptAnimal(adopter, animal);
        assertEquals(Animal.AnimalStatus.ADOPTED, animal.getAnimalStatus());
        assertTrue(staffNotification.wasNotified());
    }

}
