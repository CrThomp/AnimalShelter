public class AdoptionMatch {

    public boolean isEligible(Adopter adopter, Animal animal){
        boolean speciesMatch = adopter.getPreferredSpecies().equalsIgnoreCase(animal.getSpecies());
        boolean ageMatch = animal.getAge() >= adopter.getMinimumAge()
                && animal.getAge() <= adopter.getMaximumAge();
        return speciesMatch && ageMatch;
    }
}
