
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AnimalManagementTest {
    /**
     * This test will add an available animal
     * to the list of a new list of available animals
     * The expected outcome is 1
     */
    @Test
    void testAnimalIncreaseCounts(){
         AnimalManagement management = new AnimalManagement();
        Animal animal = new Animal(1, "Dog", 3, "Healthy",
             Animal.AnimalStatus.AVAILABLE, "Buddy");
         management.addAnimal(animal);
        assertEquals(1, management.getAnimalCount());
        }

    /**
     * This test will add an animal
     * to a new list, then remove that animal.
     * The expected outcome is 0
     */
    @Test
    void testAnimalDecreaseCounts(){
        AnimalManagement management = new AnimalManagement();
        Animal animal = new Animal(1, "Dog", 3, "Healthy",
                Animal.AnimalStatus.AVAILABLE, "Buddy");
        management.addAnimal(animal);
        management.removeAnimal(animal);
        assertEquals(0, management.getAnimalCount());
    }

    /**
     * This test will determine
     * whether the available animal count
     * is counting only available animals
     * or including other animal stats
     * ie ADOPTED, INTAKE
     */
    @Test
    void testAvailableAnimalCount(){
        AnimalManagement management = new AnimalManagement();
        Animal animal = new Animal(1, "Dog", 3, "Healthy",
                Animal.AnimalStatus.AVAILABLE, "Buddy");
        Animal animalB = new Animal(1, "Cat", 3, "Healthy",
                Animal.AnimalStatus.ADOPTED, "Charlie");
        Animal animalC = new Animal(1, "Cat", 3, "Healthy",
                Animal.AnimalStatus.INTAKE, "Lima");
        management.addAnimal(animal);
        management.addAnimal(animalB);
        management.addAnimal(animalC);
        assertEquals(1, management.getAvailableAnimalCount());
    }


}

