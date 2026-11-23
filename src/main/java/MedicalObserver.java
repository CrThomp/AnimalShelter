public class MedicalObserver implements AnimalObserver{

    @Override
    public void update(Animal animal) {
        if(animal.getAnimalStatus() == Animal.AnimalStatus.ADOPTED){
            System.out.println("Canceling medical tasks for " + animal.getId());
        }
    }
}
