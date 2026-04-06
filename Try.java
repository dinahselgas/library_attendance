
package pkgtry;

import java.util.*;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Try {
    static HashMap<String, HashMap<String, String>> attendanceMap = new HashMap<>();
    static HashMap<String, String> studentIdMap = new HashMap<>();

public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        dashboard(input);
    
    }
    
    
    public static void dashboard(Scanner input){
        while(true){
            System.out.println("----- Basic Library Attendance Logger with Departmental Categorization----");
            System.out.println("\n-------MAIN DASHBOARD------");
            System.out.println("1.Admin \n2.Student \n3.Exit");
                   
            System.out.print("Enter choice: ");
            String choice = input.nextLine();  
            System.out.println();
            String dashboardchoices = "";
           
            switch(choice){
                case "1": dashboardchoices = "Admin"; adminLogin(input); break;
                case "2": dashboardchoices = "Student"; student(input); break;
                case "3": dashboardchoices = "Exit"; System.exit(0); break;
                default:
                    System.out.println("Invalid choice, try again \n");
                    continue;
            }
        }   
    }
    
   public static void student(Scanner input){
    while(true){
        System.out.println();
        System.out.println("=======STUDENT DASHBOARD=======");

        System.out.println("\n1.Time-in \n2.Time-out");
        System.out.print("Enter choice: ");
        String in_out_choice = input.nextLine();

        if(!in_out_choice.equals("1") && !in_out_choice.equals("2")){
            System.out.println("Invalid choice, try again.");
            continue;
        }

        
        String studentID;
            while(true){
             System.out.print("Enter Student ID (format: 00-0000-00000): ");
                studentID = input.nextLine().trim();
                
                if (!studentID.matches("\\d{2}-\\d{4}-\\d{5,6}")) {
                    System.out.println("Invalid format. Example: 02-2526-019875");
                    continue;
                }else if(in_out_choice.equals("1") && studentIdMap.containsKey(studentID)){
                String existingDept = studentIdMap.get(studentID);
                System.out.println("Student ID " + studentID + " is already recorded under " + existingDept + ".");
                System.out.println("Cannot time-in to another department.\n");
                continue;
            } else {
                break;
    }
}

        if(studentID.isEmpty()){
            System.out.println("Student ID cannot be empty.");
            continue;
        }

        // NEW: Cross-department duplicate check (only block on Time-in)
        if(in_out_choice.equals("1") && studentIdMap.containsKey(studentID)){
            String existingDept = studentIdMap.get(studentID);
            System.out.println("Student ID " + studentID + " is already recorded under " + existingDept + ".");
            System.out.println("Cannot time-in to another department.\n");
            continue;
        }

        System.out.print("Enter Student's Name: ");
        String fullname = input.nextLine();

        if(fullname.matches("[a-zA-Z ]+")){
            studentdepartment(input, fullname, in_out_choice, studentID); // pass studentId
            break;
        } else {
            System.out.println("Invalid input! Letters only");
        }
    }
}

    public static void studentdepartment(Scanner input, String fullname, String in_out_choice, String studentId){
    while(true){
        System.out.println("\nDepartment \n1.CITE \n2.CMA \n3.COE \n4.SCCJ \n5.CEA \n6.CAHS");
        System.out.print("Select Department: ");
        String select = input.nextLine();
        String department = "";

        switch(select){
            case "1": department = "CITE"; in_out(input, department, fullname, in_out_choice, studentId); break;
            case "2": department = "CMA";  in_out(input, department, fullname, in_out_choice, studentId); break;
            case "3": department = "COE";  in_out(input, department, fullname, in_out_choice, studentId); break;
            case "4": department = "SCCJ"; in_out(input, department, fullname, in_out_choice, studentId); break;
            case "5": department = "CEA";  in_out(input, department, fullname, in_out_choice, studentId); break;
            case "6": department = "CAHS"; in_out(input, department, fullname, in_out_choice, studentId); break;
            default:
                System.out.print("Invalid department, try again.\n");
                continue;
        }
    }
}
    
    public static void in_out(Scanner input, String department, String fullname, String in_out_choice, String studentId){
    while(true){
        System.out.println("\nDo you want to; \n1.Confirm \n2.Cancel");
        System.out.print("Choice: ");
        String Choice = input.nextLine();

        LocalTime time = LocalTime.now();
        DateTimeFormatter time_formatter = DateTimeFormatter.ofPattern("hh:mm a");
        String current = time.format(time_formatter);

        LocalDate date = LocalDate.now();
        DateTimeFormatter date_formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        String current_date = date.format(date_formatter);

        if(Choice.equals("1")){
            attendanceMap.putIfAbsent(department, new HashMap<>());
            HashMap<String, String> deptRecords = attendanceMap.get(department);

            if(in_out_choice.equals("1")){ // TIME-IN
                if(!deptRecords.containsKey(fullname)){
                    deptRecords.put(fullname,
                        "Date: " + current_date +
                        " | Time-in: " + current +
                        " | Time-out: ---"
                    );
                    // NEW: register this student ID to this department
                    studentIdMap.put(studentId, department);
                    System.out.println("\nTime-in recorded for " + fullname + "!");
                } else {
                    System.out.println("\nAlready timed-in.\n");
                    continue;
                }

            } else if(in_out_choice.equals("2")){ // TIME-OUT
                if(deptRecords.containsKey(fullname)){
                    String oldRecord = deptRecords.get(fullname);
                    if(oldRecord.contains("Time-out: ---")){
                        String updatedRecord = oldRecord.replace("Time-out: ---", "Time-out: " + current);
                        deptRecords.put(fullname, updatedRecord);
                        System.out.println("\nTime-out recorded for " + fullname + "!");
                    } else {
                        System.out.println("\nAlready timed-out.\n");
                        continue;
                    }
                } else {
                    System.out.println("No Time-in record found. Please time-in first.");
                    continue;
                }
            }

            System.out.println("\n--- CURRENT ATTENDANCE ---");
            System.out.println(fullname + " | " + department + " | " + deptRecords.get(fullname));

            Goback(input);
            break;
        }
        if(Choice.equals("2")){
            student(input);
        } else {
            System.out.println("\nInvalid choice, try again\n");
        }
    }
}
    
                
    public static void Goback(Scanner input){
        while(true){
            System.out.println();
            System.out.println("Proceed to; \n1.Student Dashboard \n2.Main Dashboard \n3.Exit");
            System.out.print("Choice: ");
            String choice = input.nextLine();
            String proceed_to = "";
             
            switch(choice){
                case "1": proceed_to = "Student Dashboard"; student(input); break;
                case "2": proceed_to = "Dashboard"; dashboard(input); break;
                case "3": proceed_to = "Exit"; System.exit(0);
                default:
                    System.out.print("Invalid choice, try again.\n");
                    continue;
            }
        }
    }

    // Admin
    public static void adminLogin(Scanner input) {
         String ADMIN_USERNAME = "admin.phinmacoc";
        String ADMIN_PASSWORD = "admincoc!@#";

        while (true) {
            System.out.println("\n===== ADMIN LOGIN =====");

            System.out.print("Enter username: ");
            String user = input.nextLine();

            System.out.print("Enter password: ");
            String pass = input.nextLine();

            if (user.equals(ADMIN_USERNAME) && pass.equals(ADMIN_PASSWORD)) {
                System.out.println("Login successful!");
                adminDepartment(input);
                return;
            } else {
                System.out.println("Invalid credentials, try again.");
            }
        }
    }
 

    public static void adminDepartment(Scanner input) {
        while (true) {
            System.out.println("\n===== VIEW DEPARTMENTS =====");
            System.out.println("1. CITE");
            System.out.println("2. CMA");
            System.out.println("3. COE");
            System.out.println("4. SCCJ");
            System.out.println("5. CEA");
            System.out.println("6. CAHS");
            System.out.println("7. Next");

            System.out.print("Select choice: ");
            String select = input.nextLine();

            String department = "";

            switch (select) {
                case "1": department = "CITE"; break;
                case "2": department = "CMA"; break;
                case "3": department = "COE"; break;
                case "4": department = "SCCJ"; break;
                case "5": department = "CEA"; break;
                case "6": department = "CAHS"; break;
                case "7": adminback(input); return;
                default:
                    System.out.println("Invalid choice, try again.");
                    continue;
            }

            System.out.println("\n--- " + department + " ATTENDANCE ---");

            if (attendanceMap.containsKey(department)) {
                HashMap<String, String> deptRecords = attendanceMap.get(department);
                for (Map.Entry<String, String> entry : deptRecords.entrySet()) {
                    System.out.println(entry.getKey() + " | " + department + " | " + entry.getValue());
                }
            } else {
                System.out.println("No records found.");
            }
        }
    }

    public static void adminback(Scanner input) {
        while (true) {
            System.out.println("\nProceed to:");
            System.out.println("1. View Departments'");
            System.out.println("2. Log out");
            System.out.println("3. Exit");

            System.out.print("Choice: ");
            String choice = input.nextLine();

            switch (choice) {
                case "1": adminDepartment(input); return;
                case "2": System.out.println("Log out Successfully!\n"); dashboard(input); break;
                case "3": System.exit(0); break;
                default: System.out.println("Invalid choice, try again.");
            }
        }
    }
}