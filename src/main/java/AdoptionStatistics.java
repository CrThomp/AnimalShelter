/**
 *
 */

public class AdoptionStatistics implements AnimalObserver{
    private int adoptionCount;

    @Override
    public void update(Animal animal) {
        if(animal.getAnimalStatus() == Animal.AnimalStatus.ADOPTED){
            adoptionCount++;
        }
    }

    /**
     * This returns the amount of animals adopted
     * @return
     */
    public int getAdoptionCount(){
        return adoptionCount;
    }
}
