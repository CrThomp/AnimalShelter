/**
 * This class is meant to implement the Animal Observer
 * Design pattern.
 *
 * Version 1.0
 */

public interface AnimalObserver {
    /**
     * This method is called whenever an
     * animal's state changes
     * @param animal the animal whose state changed
     */
    void update(Animal animal);
}
