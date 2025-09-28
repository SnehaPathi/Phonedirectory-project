import java.util.Scanner;

class Student {
    private String id;
    private String name;
    private char gender;
    private String branch;
    public void setId(String id) 
    {
        if (id.length() == 9 && id.matches("\\d+")) {
            this.id = id;
        } else {
            System.out.println("ID must be a 9-digit number.");
        }
    }

    public void setName(String name) {
        if (name.matches("[a-zA-Z\\s]+")) {
            this.name = name;
        } else {
            System.out.println("Name must not contain special characters or digits.");
        }
    }

    public void setGender(char gender) {
        if (gender == 'M' || gender == 'F') {
            this.gender = gender;
        } else {
            System.out.println("Gender must be either 'M' or 'F'.");
        }
    }

    public void setBranch(String branch) {
        if (branch.equals("ECE") || branch.equals("CSE") || branch.equals("ME") || 
            branch.equals("ECSE") || branch.equals("CE") || branch.equals("BT") || branch.equals("EEE")) {
            this.branch = branch;
        } else {
            System.out.println("Branch must be one of ECE, CSE, ME, ECSE, CE, BT, or EEE.");
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public char getGender() {
        return gender;
    }

    public String getBranch() {
        return branch;
    }
    public String toString() {
        return "Student ID: " + id + "\nName: " + name + "\nGender: " + gender + "\nBranch: " + branch;
    }
}
public class StudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student student1 = new Student();
        
        System.out.println("Enter details for Student 1:");
        System.out.print("Enter ID (9 digits): ");
        String id1 = sc.nextLine();
        student1.setId(id1);
        System.out.print("Enter Name: ");
        String name1 = sc.nextLine();
        student1.setName(name1);
        System.out.print("Enter Gender (M/F): ");
        char gender1 = sc.next().charAt(0);
        sc.nextLine(); 
        student1.setGender(gender1);
        System.out.print("Enter Branch (ECE/CSE/ME/ECSE/CE/BT/EEE): ");
        String branch1 = sc.nextLine();
        student1.setBranch(branch1);
        System.out.println("\nStudent 1 Details:\n" + student1);
        
    }
}
