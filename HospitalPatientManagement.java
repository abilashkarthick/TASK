import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Patient {
    private int id;
    private String name;
    private int age;

    public Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return id + " " + name + " " + age;
    }
}

public class HospitalPatientManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Patient> patients = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            int age = sc.nextInt();
            patients.add(new Patient(id, name, age));
        }

        int searchId = sc.nextInt();
        int updateId = sc.nextInt();
        int newAge = sc.nextInt();
        int removeId = sc.nextInt();

        Patient found = null;
        for (Patient p : patients) {
            if (p.getId() == searchId) {
                found = p;
                break;
            }
        }
        if (found != null) {
            System.out.println("Patient Found: " + found);
        } else {
            System.out.println("Patient Not Found: " + searchId);
        }

        for (Patient p : patients) {
            if (p.getId() == updateId) {
                p.setAge(newAge);
                System.out.println("Patient Age Updated Successfully");
                break;
            }
        }

        Iterator<Patient> it = patients.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == removeId) {
                it.remove();
                System.out.println("Patient Removed Successfully");
                break;
            }
        }

        System.out.println("Final Patient List:");
        for (Patient p : patients) {
            System.out.println(p);
        }
        sc.close();
    }
}
