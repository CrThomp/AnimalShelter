public class AdoptionMatch {

    public boolean isEligible(Adopter adopter, Animal animal){
        boolean speciesMatch = adopter.getPreferredSpecies().equalsIgnoreCase(animal.getSpecies());
        if(speciesMatch == false){
            return false;
        }
        boolean ageMatch = animal.getAge() >= adopter.getMinimumAge()
                && animal.getAge() <= adopter.getMaximumAge();
        if(ageMatch == false){
            return false;
        }
        boolean available = animal.getAnimalStatus() == Animal.AnimalStatus.AVAILABLE;
        if(available == false){
            return false;
        }
        return speciesMatch && ageMatch && available;
    }
}
