import java.io.*;
import java.util.*;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        // Taking input
        System.out.println("Enter 5 elements:");
        for (int i = 0; i < 5; i++) {
            list.add(sc.nextLine());
        }

        File file = new File("Desktop/data.txt");

        try {
            // Writing to file
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            for (String s : list) {
                bw.write(s);
                bw.newLine();
            }
            bw.close();

            // Reading from file
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            System.out.println("\nData from file:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

            // Deleting file
            if (file.delete()) {
                System.out.println("\nFile deleted successfully.");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}