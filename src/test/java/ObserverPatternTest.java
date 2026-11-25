
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ObserverPatternTest{
    private Animal animal;
    private Adopter adopter;

    @BeforeEach
    void setup() {
        animal = new Animal(1, "Dog", 2,
                "Healthy", Animal.AnimalStatus.AVAILABLE, "Fido");
        adopter = new Adopter("A", "John", "Dog",
                2, 10);
    }

    /**
     * This test will determine if the
     * animal statistics list for adopted
     * animals is updated after an animal is
     * adopted, expect 1 as the return
     */
    @Test
    void testAdoptionStatisticsUpdatedWhenAnimalAdopted(){
        AdoptionStatistics stat = new AdoptionStatistics();
        animal.addObserver(stat);
        animal.setAnimalStatus(Animal.AnimalStatus.ADOPTED);
        assertEquals(1, stat.getAdoptionCount());
    }

    /**
     * This test will determine of the
     * animal observers are receiving the notification
     * when the setAnimalStatus() method is called
     */
    @Test
    void testMultipleObserversReceiveNotification(){
        AdoptionStatistics stat = new AdoptionStatistics();
        MedicalObserver medicalObserver = new MedicalObserver();
        animal.addObserver(stat);
        animal.addObserver(medicalObserver);
        animal.setAnimalStatus(Animal.AnimalStatus.ADOPTED);
        assertEquals(1, stat.getAdoptionCount());

    }
}
