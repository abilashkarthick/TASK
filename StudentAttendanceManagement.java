import java.util.ArrayList;
import java.util.Scanner;

public class StudentAttendanceManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> attendance = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            attendance.add(sc.nextInt());
        }

        int addRoll = sc.nextInt();
        int removeRoll = sc.nextInt();
        int searchRoll = sc.nextInt();

        attendance.add(addRoll);
        System.out.println("Student Added: " + addRoll);

        attendance.remove(Integer.valueOf(removeRoll));
        System.out.println("Student Removed: " + removeRoll);

        if (attendance.contains(searchRoll)) {
            System.out.println("Student " + searchRoll + " is Present");
        } else {
            System.out.println("Student " + searchRoll + " is Absent");
        }

        System.out.println("Final Attendance: " + attendance);
        sc.close();
    }
}
