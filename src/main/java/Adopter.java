public class Adopter {
    private String adopterId;
    private String name;
    private String preferredSpecies;
    private int minimumAge;
    private int maximumAge;

    public Adopter(String adopterId, String name, String preferredSpecies, int minimumAge, int maximumAge){
        this.adopterId = adopterId;
        this.name = name;
        this.preferredSpecies = preferredSpecies;
        this.minimumAge = minimumAge;
        this.maximumAge = maximumAge;
    }
    public String getAdopterId(){
        return adopterId;
    }
    public String getName(){
        return name;
    }
    public String getPreferredSpecies(){
        return preferredSpecies;
    }
    public int getMinimumAge(){
        return minimumAge;
    }
    public int getMaximumAge(){
        return maximumAge;
    }
    @Override
    public String toString(){
        return "Adopter{" + "id='" + adopterId + '\''
                + ", name='" + name + '\''
                + ", preferredSpecies='" + preferredSpecies + '\''
        + ", minimumAge=" + minimumAge
        + ", maximumAge=" + maximumAge + '}';
    }
}
