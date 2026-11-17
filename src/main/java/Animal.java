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
    private String animalStatus;

    /**
     * Constructor to initiate animal
     * @param id
     * @param species
     * @param age
     * @param healthStatus
     * @param animalStatus
     */
    public Animal(int id, String species, int age, String healthStatus, String animalStatus){
        this.id = id;
        this.species = species;
        this.age = age;
        this.healthStatus = healthStatus;
        this.animalStatus = animalStatus;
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
    public String getAnimalStatus(){
        return  animalStatus;
    }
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
    public void setAnimalStatus(String animalStatus){
        this.animalStatus = animalStatus;
    }
}
