public class Staff {
    private String staffId;
    private String name;
    private StaffRole role;
    private int capacity;
    private int currentAssignments;

    public Staff(String staffId, String name, StaffRole role, int capacity){
        if (capacity < 1){
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }
        this.staffId = staffId;
        this.name = name;
        this.role = role;
        this.capacity = capacity;
        this.currentAssignments = 0;
    }
    public String getStaffId() {
        return staffId;
    }
    public String getName() {
        return name;
    }
    public StaffRole getRole(){
        return role;
    }
    public int getCapacity(){
        return capacity;
    }
    public int getCurrentAssignments(){
        return currentAssignments;
    }
    public boolean hasCapacity(){
        return currentAssignments < capacity;
    }
    public boolean assignTask(){
        if(!hasCapacity()){
            return false;
        }
        currentAssignments++;
        return true;
    }
    public void completeTask(){
        if(currentAssignments > 0){
            currentAssignments--;
        }
    }

    @Override
    public String toString(){
        return "Staff{" +
                "staffId='" + staffId + '\''
                + ", name='" + name + '\''
                + ", role=" + role
                + ", capacity=" + capacity
                + ", currentAssignments=" + currentAssignments
                + '}';

    }
}
