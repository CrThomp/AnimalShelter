public class AdoptionMatch {

    public boolean isEligible(Adopter adopter, Animal animal){
        return adopter.getPreferredSpecies().equalsIgnoreCase(animal.getSpecies());
    }
}
