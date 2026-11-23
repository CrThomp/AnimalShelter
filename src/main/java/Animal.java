/**
 * This class is initiating the animal object
 * The animal will have the parameters:
 * int id
 * String species (Maybe change to Enum?)
 * int age
 * String healthStatus (Maybe change to Enum?)
 * String animalStatus (Switch to Enum?)
 *
 */

import java.util.ArrayList;
import java.util.List;


public class Animal {
    private int id;
    private String species;
    private int age;
    private String healthStatus;
    private String name;
    private List<AnimalObserver> observers = new ArrayList<>();
    enum AnimalStatus {
        INTAKE, AVAILABLE, PENDING, ADOPTED
    }
    private AnimalStatus animalStatus;
    /**
     * Constructor to initiate animal
     * @param id
     * @param species
     * @param age
     * @param healthStatus
     * @param status
     * @param name
     */
    public Animal(int id, String species, int age, String healthStatus, AnimalStatus status, String name){
        this.id = id;
        this.species = species;
        this.age = age;
        this.healthStatus = healthStatus;
        this.animalStatus = animalStatus;
        this.name = name;
    }

    /**
     * Getters to return this.RETURN
     * @return
     */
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
    public AnimalStatus getAnimalStatus(){
        return  animalStatus;
    }
    public String getName(){ return name; }
    /**
     * Setters to set variables
     * @param id
     */
    public void setId(int id){
        this.id = id;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public void setSpecies(String species){
        this.species = species;
    }
    public void setHealthStatus(String healthStatus){
        this.healthStatus = healthStatus;
    }
    public void setAnimalStatus(AnimalStatus animalStatus){
        this.animalStatus = animalStatus;
    }
    public void addObserver(AnimalObserver observer){
        observers.add(observer);
    }
    public void removeObserver(AnimalObserver observer){
        observers.remove(observer);
    }
    private void notifyObservers(){
        for(AnimalObserver observer : observers){
            observer.update(this);
        }
    }
    public void setStatus(AnimalStatus status){
        this.animalStatus = status;
        notifyObservers();
    }
}
