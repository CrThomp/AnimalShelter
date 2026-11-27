public  class TestObserver implements AnimalObserver {
    private boolean notified;

    @Override
    public void update(Animal animal){
        notified = true;
    }
    public boolean wasNotified(){
        return notified;
    }
}
