import java.util.Random;

public class Simulation {
    private ShelterFacade shelter;
    private AnimalManagement animalManagement;
    private Random random;
    private int count;

    public Simulation(long seed){
        this.animalManagement = new AnimalManagement();
        this.shelter = new ShelterFacade(animalManagement, new StaffManagement(),
        new AdoptionMatch(), new CareScheduling(), new MedicalScheduling());
        this.random = new Random(seed);
        initializeAnimals();
    }
    public void initializeAnimals(){
        Animal animal = new Animal(1, "Dog", 2, "Healthy",
                Animal.AnimalStatus.AVAILABLE, "Fido");
        Animal animal2 = new Animal(2, "Cat", 3, "Healthy",
                Animal.AnimalStatus.AVAILABLE, "Charlie");
        Animal animal3 = new Animal(3, "Dog", 4, "Healthy",
                Animal.AnimalStatus.INTAKE, "Rufus");
        Animal animal4 = new Animal(4, "Cat", 5, "Healthy",
                Animal.AnimalStatus.AVAILABLE, "Figaro");
        Animal animal5 = new Animal(5, "Cat", 6, "Healthy",
                Animal.AnimalStatus.ADOPTED, "Louis");
        animalManagement.addAnimal(animal);
        animalManagement.addAnimal(animal2);
        animalManagement.addAnimal(animal3);
        animalManagement.addAnimal(animal4);
        animalManagement.addAnimal(animal5);
    }

    public void run(int days){
        for(int day = 1; day <= days; day++){
            System.out.println("Cycle: " + day + ".");
            shelter.processDay();
            simulateEvents(day);
        }
        printSummary();
    }
    private void simulateEvents(int day){
        int roll = random.nextInt(100);
        if(roll < 40){
            System.out.println("Event: New animal intake");
            Animal intake = new Animal(100+day, "Dog", random.nextInt(10) + 1,
                    "Healthy", Animal.AnimalStatus.INTAKE, "New Fido");
            shelter.intakeAnimal(intake);

        }
        if(roll < 70){
            Animal newAdopt = animalManagement.getAnimals().stream().
                    filter(a -> a.getAnimalStatus() == Animal.AnimalStatus.AVAILABLE)
                    .findFirst().orElse(null);
            if(newAdopt != null){
                Adopter adopter = new Adopter(count + 1,
                        "Stacey", "Dog", 1, 5);
            }
        }
    }
}
