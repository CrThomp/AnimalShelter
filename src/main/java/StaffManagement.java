
import java.util.ArrayList;
import java.util.List;

public class StaffManagement {

    private List<Staff> staffMembers;


    public StaffManagement() {
        this.staffMembers = new ArrayList<>();
    }
    public void addStaff(Staff staff){
        staffMembers.add(staff);
    }
    public int getStaffCount(){
        return staffMembers.size();
    }

    public void assignTasks(){
        for(Staff staff : staffMembers){
            System.out.println(staff.getName() +
                    " assigned tasks.");
        }
    }
}
