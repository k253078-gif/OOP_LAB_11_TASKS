import java.io.*;
import java.util.*;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        File file = new File(name + ".txt");

        ArrayList<String> courses = new ArrayList<>();

        int pfLab, pfTheory;

        System.out.print("Enter PF Lab marks: ");
        pfLab = sc.nextInt();

        System.out.print("Enter PF Theory marks: ");
        pfTheory = sc.nextInt();

        // Course Registration
        courses.add("Math");
        courses.add("English");

        if (pfLab >= 50 && pfTheory >= 50) {
            courses.add("OOP Lab");
            courses.add("OOP Theory");
        }

        // Credit hours check (max 15 hours)
        int totalCredits = courses.size() * 3;

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            bw.write("Name: " + name + "\nID: " + id + "\n");

            bw.write("Courses:\n");
            for (String c : courses) {
                bw.write(c + "\n");
            }

            bw.write("Total Credit Hours: " + totalCredits);
            bw.close();

            // Reading
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}