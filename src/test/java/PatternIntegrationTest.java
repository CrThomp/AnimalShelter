
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PatternIntegrationTest {

    @Test
    void testFacadeAdoptiontriggerObserver(){
        Animal animal = new Animal(1, "Dog", 3, "Healthy",
                Animal.AnimalStatus.AVAILABLE, "Fido");
        AdoptionStatistics stats = new AdoptionStatistics();
        animal.addObserver(stats);
        ShelterFacade shelter = new ShelterFacade(new AnimalManagement(),
                new StaffManagement(), new AdoptionMatch(),
                new CareScheduling(), new MedicalScheduling());
        Adopter adopter = new Adopter("1", "John", "Dog", 1, 10);
        shelter.adoptAnimal(adopter, animal);
        assertEquals(Animal.AnimalStatus.ADOPTED, animal.getAnimalStatus());
        assertEquals(1, stats.getAdoptionCount());
    }
}
