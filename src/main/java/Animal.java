
import java.util.ArrayList;
import java.util.List;


public class Animal {
    private int id;
    private String species;
    private int age;
    private String healthStatus;
    private String animalStatus;

    public Animal(int id, String species, int age, String healthStatus, String animalStatus){
        this.id = id;
        this.species = species;
        this.age = age;
        this.healthStatus = healthStatus;
        this.animalStatus = animalStatus;
    }
    public int getId(){
        return id;
    }
    public String getSpecies(){
        return species;
    }
    public int getAge(){
        return age;
    }
    public String getHealthStatus(){
        return healthStatus;
    }
    public String getAnimalStatus(){
        return  animalStatus;
    }
}
