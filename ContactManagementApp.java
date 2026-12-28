import java.util.ArrayList;
import java.util.Scanner;

public class ContactManagementApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        ArrayList<String> contacts = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            contacts.add(sc.nextLine().trim());
        }

        String searchName = sc.nextLine().trim();
        String oldName = sc.nextLine().trim();
        String newName = sc.nextLine().trim();
        String deleteName = sc.nextLine().trim();

        if (contacts.contains(searchName)) {
            System.out.println("Contact Found: " + searchName);
        } else {
            System.out.println("Contact Not Found: " + searchName);
        }

        int idx = contacts.indexOf(oldName);
        if (idx != -1) {
            contacts.set(idx, newName);
            System.out.println("Contact Updated Successfully");
        }

        if (contacts.remove(deleteName)) {
            System.out.println("Contact Deleted Successfully");
        }

        System.out.println("Final Contacts: " + contacts);
        sc.close();
    }
}
