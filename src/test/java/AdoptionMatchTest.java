import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdoptionMatchTest {
    //I'm lazy so these are implemented animals and adopter sets
    Animal animal = new Animal(1, "Dog", 3, "Healthy",
            Animal.AnimalStatus.AVAILABLE, "Buddy");
    Animal animal2 = new Animal(2, "Cat", 1, "Healthy",
    Animal.AnimalStatus.AVAILABLE, "Charlie");
    Animal animal3 = new Animal(3, "Dog", 11, "Healthy",
            Animal.AnimalStatus.AVAILABLE, "Lima");
    Animal animal4 = new Animal(4, "Dog", 1, "Healthy",
            Animal.AnimalStatus.AVAILABLE, "Perry");
    Animal animal5 = new Animal(5, "Dog", 1, "Healthy",
            Animal.AnimalStatus.INTAKE, "Noel");
    Adopter adopter = new Adopter("A", "John", "Dog",
            2, 10);

    /**
     * This test will determine
     * if an adopter (paired with the animal
     * in their restrictions) returns true
     */
    @Test
    public void AdoptionMatchTest() {
        AdoptionMatch adoptionMatch = new AdoptionMatch();
        boolean result = adoptionMatch.isEligible(adopter, animal);
        assertTrue(result);
        assertTrue(adoptionMatch.isEligible(adopter, animal));
    }

    /**
     * This test will determine if an
     * adopter paired with the wrong species
     * will return false
     */
    @Test
    void testNoAdoptionMatchSpecies() {
        AdoptionMatch adoptionMatch = new AdoptionMatch();
        boolean result = adoptionMatch.isEligible(adopter, animal2);
        assertFalse(result);
        assertFalse(adoptionMatch.isEligible(adopter, animal2));

    }

    /**
     * This test will determine if an
     * adopter paired with the wrong age (min)
     * will return false
     */
    @Test
    void testNoAdoptionMatchMinAge(){
        AdoptionMatch adoptionMatch = new AdoptionMatch();
        boolean result =  adoptionMatch.isEligible(adopter, animal4);
        assertFalse(result);
        assertFalse(adoptionMatch.isEligible(adopter, animal4));
    }

    /**
     * This test will determine if an
     * adopter paired with the wrong age (max)
     * will return false
     */
    @Test
    void testNoAdoptionMatchMaxAge(){
        AdoptionMatch adoptionMatch = new AdoptionMatch();
        boolean result  =  adoptionMatch.isEligible(adopter, animal3);
        assertFalse(result);
        assertFalse(adoptionMatch.isEligible(adopter, animal3));
    }

    /**
     * This test will determine
     * if an adopter paired with an
     * unavailable animal will return false
     */
    @Test
    void testNoAdoptionMatchAnimalNotAvailable(){
        AdoptionMatch adoptionMatch = new AdoptionMatch();
        Animal animal6 = new Animal(1, "Dog", 3, "Healthy",
                Animal.AnimalStatus.INTAKE, "Buddy");
        boolean result = adoptionMatch.isEligible(adopter, animal6);
        assertFalse(result);
        assertEquals(Animal.AnimalStatus.INTAKE, animal6.getAnimalStatus());
    }
}
