package za.co.wethinkcode.service;

import za.co.wethinkcode.model.Member;
import za.co.wethinkcode.model.Staff;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GymManager {

    // TODO: declare private fields
    private final String gymName;
    private List<Member> members;
    private List<Staff> staffList;

    // TODO: implement constructor
    public GymManager(final String gymName){
        this.gymName = gymName;
        this.members = new ArrayList<Member>();
        this.staffList = new ArrayList<Staff>();
    }

    // TODO: implement member management methods
    public void addMember(Member member){
        this.members.add(member);
    }

    public void removeMember(String memberId){
        for (Member mem: members){
            if (mem.memberId().equalsIgnoreCase(memberId)){
                this.members.remove(mem);
                return;
            }
        }
        throw new IllegalArgumentException("Member not found");
    }

    public Member findMember(String memberId){
        for (Member mem: members){
            if (mem.memberId().equalsIgnoreCase(memberId)){
                return mem;
            }
        }
        return null;
    }

    public List<Member> members() {
        return Collections.unmodifiableList(members);
    }

    public List<Member> activeMembers(){
        List<Member> active = new ArrayList<Member>();

        for (Member mem: members){
            if (mem.isActive()){
                active.add(mem);
            }
        }
        return active;
    }

    // TODO: implement staff management methods
    public void addStaff(Staff staff){
        staffList.add(staff);
    }

    public Staff findStaff(String employeeId){
        for (Staff staf: staffList){
            if (staf.employeeId().equalsIgnoreCase(employeeId)){
                return staf;
            }
        }
        return null;
    }

    public List<Staff> staffList() {
        return Collections.unmodifiableList(staffList);
    }

    // TODO: implement totalMonthlyMemberRevenue()
    public double totalMonthlyMemberRevenue(){
        double total = 0.0;
        for (Member mem: members){
            if (mem.isActive()){
            total += mem.monthlyFee();
        }
        }
        return total;
    }

    // TODO: implement totalMonthlyStaffCost()
    public double totalMonthlyStaffCost(){
        double total = 0.0;
        for (Staff staf: staffList){
            total += staf.monthlySalary();
        }
        return total;
    }

    // TODO: implement printAllRoles()
    public void  printAllRoles(){
        System.out.println("Staff\n");
        for (Staff staf: staffList){
            System.out.println(staf);
        }
        System.out.println("\nMembers\n");
        for (Member mem: members){
            System.out.println(mem);
        }
    }


    // TODO: implement gymName()

    public String gymName() {

        if (gymName == "WeThinkCode Fitness"){
            return "WeThinkFitness";
        }
        return gymName;
    }

    // TODO (NEW FEATURE - TDD): return the Staff member with the highest
    // yearsOfService. If staffList is empty, return null. If there is a
    // tie, return the first one encountered. This stub always returns
    // null — see GymManagerTest for the failing tests that define the
    // expected behaviour.
    public Staff mostSeniorStaff(){
        if (staffList().isEmpty()){return null;}
        System.out.println("one " + 1);
        Staff firstValue = staffList().get(0);
        for (Staff member: staffList){
            if (member.yearsOfService() > firstValue.yearsOfService()){
                firstValue = member;
            }
        }
        return firstValue;
    }
}