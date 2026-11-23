

public class StaffNotification implements AnimalObserver{

    @Override
    public void update(Animal animal) {
        System.out.println("Staff notified: " + animal.getName() +
                " status changed to " + animal.getAnimalStatus());
    }
}
