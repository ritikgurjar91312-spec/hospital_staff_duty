import java.util.Scanner;

public class MainHospital {
    public static void main(String[] args) {
        Database db = new Database();
        Scanner sc = new Scanner(System.in);

        String[] depts = {"OPD", "Emergency", "ICU", "Radiology", "Pathology", "Pharmacy"};
        String[] shifts = {"Morning", "Night", "Evening"};

        while (true) {
            try {
                System.out.println("\n==============================");
                System.out.println("||     HOSPITAL SYSTEM      ||");
                System.out.println("==============================");
                System.out.println("1. Add Staff\n2. Modify Staff\n3. Display Records\n4. Remove Staff\n5. Search Staff\n6. Exit");
                System.out.print("Choose Option: ");
                
                String input = sc.nextLine();
                int choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        char more;
                        do {
                            System.out.println("------------------------------");
                            System.out.print("ID: "); 
                            int id = Integer.parseInt(sc.nextLine());
                            System.out.print("Name: "); 
                            String name = sc.nextLine();

                            // Dept selection logic
                            String deptSelected = "";
                            while (true) {
                                try {
                                    System.out.print("Select Dept (1:OPD, 2:Emergency, 3:ICU, 4:Radiology, 5:Pathology, 6:Pharmacy): ");
                                    int dNo = Integer.parseInt(sc.nextLine());
                                    if (dNo >= 1 && dNo <= 6) {
                                        deptSelected = depts[dNo - 1];
                                        break;
                                    }
                                    System.out.println(" Invalid! Enter number between 1-6.");
                                } catch (NumberFormatException e) {
                                    System.out.println(" Please enter a NUMBER.");
                                }
                            }

                            String shiftSelected = "";
                            while (true) {
                                try {
                                    System.out.print("Select Shift (1:Morning, 2:Night, 3:Evening): ");
                                    int sNo = Integer.parseInt(sc.nextLine());
                                    if (sNo >= 1 && sNo <= 3) {
                                        shiftSelected = shifts[sNo - 1];
                                        break;
                                    }
                                    System.out.println("Invalid! Enter number between 1-3.");
                                } catch (NumberFormatException e) {
                                    System.out.println(" Please enter a NUMBER.");
                                }
                            }

                            db.addStaff(new Staff(id, name, deptSelected, shiftSelected));
                            System.out.print("Add another? (y/n): ");
                            more = sc.nextLine().toLowerCase().charAt(0);
                        } while (more == 'y');
                        break;

                    case 2: 
                        System.out.print("Enter ID to modify: ");
                        try {
                            int mid = Integer.parseInt(sc.nextLine());
                            Staff s = db.getStaffById(mid);
                            
                            if (s != null) {
                                System.out.println("--- Modifying Staff ID: " + s.getId() + " ---");
                                
                                System.out.print("New Name (Current: " + s.getName() + "): "); 
                                s.setName(sc.nextLine());
                                
                                while (true) {
                                    try {
                                        System.out.print("New Dept (1:OPD, 2:Emergency, 3:ICU, 4:Radiology, 5:Pathology, 6:Pharmacy): ");
                                        int dNo = Integer.parseInt(sc.nextLine());
                                        if (dNo >= 1 && dNo <= 6) {
                                            s.setDept(depts[dNo - 1]); 
                                            break;
                                        }
                                        System.out.println(">> Invalid! Enter number between 1-6.");
                                    } catch (NumberFormatException e) {
                                        System.out.println("Don`t Write name only write from NUMBER (1-6) .");
                                    }
                                }


                                while (true) {
                                    try {
                                        System.out.print("New Shift (1:Morning, 2:Night, 3:Evening): ");
                                        int sNo = Integer.parseInt(sc.nextLine());
                                        if (sNo >= 1 && sNo <= 3) {
                                            s.setShift(shifts[sNo - 1]); 
                                            break;
                                        }
                                        System.out.println(" Invalid! Enter number between 1-3.");
                                    } catch (NumberFormatException e) {
                                        System.out.println(" Please enter a NUMBER.");
                                    }
                                }
                                
                                System.out.println("Staff record updated successfully!");
                            } else {
                                System.out.println("ID not found.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid ID format. Please enter a numeric ID.");
                        }
                        break;
                    case 3:
                        System.out.println("1. All Records\n2. Department Wise");
                        int dOpt = Integer.parseInt(sc.nextLine());
                        if (dOpt == 2) {
                            System.out.print("Enter Dept Name: ");
                            db.showRecords(2, sc.nextLine());
                        } else db.showRecords(1, "");
                        break;

                    case 4:
                        System.out.print("Enter ID to remove: ");
                        db.removeStaff(Integer.parseInt(sc.nextLine()));
                        break;

                    case 5:
                        System.out.println("1. Search by ID\n2. Search by Name");
                        int sOpt = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter search query: ");
                        db.search(sOpt, sc.nextLine());
                        break;

                    case 6:
                        System.out.println("** Thank You For Use**");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice, try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input Please Select number (1-6) .");
            } catch (Exception e) {
                System.out.println("Invalid Input.");
            }
        }
    }
}