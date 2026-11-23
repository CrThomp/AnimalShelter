
import java.util.ArrayList;
import java.util.List;

public class AnimalManagement {
    private List<Animal> animals;

    public AnimalManagement(){
        this.animals = new ArrayList<>();
    }
    public void addAnimal(Animal animal){
        animals.add(animal);
    }
    public List<Animal> getAnimals(){
        return animals;
    }
    public int getAnimalCount(){
        return animals.size();
    }
    public void updateStatus(Animal animal,
                             Animal.AnimalStatus status){
        animal.setAnimalStatus(status);
    }
    public void removeAnimal(Animal animal){
        animals.remove(animal);
    }
    public int getAvaialableAnimalCount(){
        int count = 0;
        for(Animal animal : animals){
            if(animal.getAnimalStatus()
                    == Animal.AnimalStatus.AVAILABLE){
                count++;
            }
        }
        return count;
    }
}
