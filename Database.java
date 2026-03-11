import java.util.ArrayList;

public class Database {
    private ArrayList<Staff> staffList = new ArrayList<>();

    public void addStaff(Staff s) {
        staffList.add(s);
        System.out.println("\nStaff added successfully.");
        System.out.println("------------------------------");
    }

    public void showRecords(int mode, String filter) {
        if (staffList.isEmpty()) {
            System.out.println("Empty");
            return;
        }
        System.out.println("\nID    | NAME            | DEPT            | SHIFT");
        System.out.println("--------------------------------------------------");
        for (Staff s : staffList) {
            if (mode == 1 || s.getDept().equalsIgnoreCase(filter)) {
                System.out.printf("%-5d | %-15s | %-15s | %-10s\n", 
                    s.getId(), s.getName(), s.getDept(), s.getShift());
            }
        }
    }

    public void search(int mode, String query) {
        boolean found = false;
        for (Staff s : staffList) {
            boolean match = (mode == 1) ? (s.getId() == Integer.parseInt(query)) 
                                        : (s.getName().equalsIgnoreCase(query));
            if (match) {
                System.out.println("  Found: " + s.getName() + " [" + s.getDept() + "]");
                found = true;
            }
        }
        if (!found) System.out.println("No record found.");
                    System.out.println("------------------------------");
    }

    public Staff getStaffById(int id) {
        for (Staff s : staffList) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public void removeStaff(int id) {
        if (staffList.removeIf(s -> s.getId() == id)) System.out.println("  Removed.");
        else System.out.println("ID not found.");
                System.out.println("--------------------");
    }
}