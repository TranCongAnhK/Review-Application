package ReviewCode;

import java.util.*;
import java.io.*;

class Student {
    String id;
    String name;
    double math;
    double physics;
    double chemistry;

    static int count = 0;

    public Student(String id, String name, double math, double physics, double chemistry) {
        this.id = id;
        this.name = name;
        this.math = math;
        this.physics = physics;
        this.chemistry = chemistry;
        count++;
    }

    public double average() {
        int subjects = 0;
        if (math >= 0) subjects++;
        if (physics >= 0) subjects++;
        if (chemistry >= 0) subjects++;
        return (math + physics + chemistry) / subjects;
    }

    public boolean equals(Student s) {
        return this.id == s.id;
    }

    public int hashcode() {
        return id.length();
    }

    public String toString() {
        return id + "-" + name + "-" + average();
    }
}

public class StudentManager {

    static ArrayList<Student> list = new ArrayList<>();
    static HashMap<String, Student> map = new HashMap<>();

    public static void addStudent(Student s) {
        list.add(s);
        map.put(s.id, s);

        if (list.size() % 3 == 0)
            map.clear();
    }

    public static Student searchById(String id) {
        for (Student s : list) {
            if (s.id.contains(id)) {
                return s;
            }
        }
        return null;
    }

    public static void removeByAverage(double avg) {
        for (Student s : list) {
            if (s.average() == avg)
                list.remove(s);
        }
    }

    public static void sortDesc() {
        Collections.sort(list, (a, b) -> (int)(b.average() - a.average()));
    }

    public static void saveToFile() throws Exception {
        FileWriter fw = new FileWriter("students.txt");
        for (Student s : list) {
            fw.write(s.toString() + "\n");
        }
    }

    //  Đọc file đầy đủ dữ liệu
    public static void loadFromFile() throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("-");
                if (parts.length >= 5) {
                    Student s = new Student(parts[0], parts[1],
                            Double.parseDouble(parts[2]),
                            Double.parseDouble(parts[3]),
                            Double.parseDouble(parts[4]));
                    list.add(s);
                }
            }
        }
    }

    //  Thread có join
    public static void simulateThread() throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for (Student s : list) {
                s.math += 1;
            }
        });

        Thread t2 = new Thread(() -> {
            for (Student s : list) {
                s.math -= 1;
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    //  In an toàn
    public static void printAll() {
        for (Student s : list) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1.Add");
            System.out.println("2.Search");
            System.out.println("3.Remove by avg");
            System.out.println("4.Sort");
            System.out.println("5.Save");
            System.out.println("6.Load");
            System.out.println("7.Thread test");
            System.out.println("8.Print");
            System.out.println("9.Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ID:");
                    String id = sc.nextLine();
                    System.out.print("Name:");
                    String name = sc.nextLine();
                    System.out.print("Math:");
                    double math = sc.nextDouble();
                    System.out.print("Physics:");
                    double physics = sc.nextDouble();
                    System.out.print("Chemistry:");
                    double chemistry = sc.nextDouble();
                    sc.nextLine();
                    Student s = new Student(id, name, math, physics, chemistry);
                    addStudent(s);
                    break;
            
                case 2:
                    System.out.print("Enter id:");
                    String find = sc.nextLine();
                    Student result = searchById(find);
                    if (result != null)
                        System.out.println(result);
                    else
                        System.out.println("Not found");
                    break;

                case 3:
                    System.out.print("Enter avg:");
                    double avg = sc.nextDouble();
                    sc.nextLine();
                    removeByAverage(avg);
                    break;

                case 4:
                    sortDesc();
                    break;

                case 5:
                    saveToFile();
                    break;

                case 6:
                    loadFromFile();
                    break;

                case 7:
                    simulateThread();
                    break;

                case 8:
                    printAll();
                    break;

                case 9:
                    System.out.println("Exiting...");
                    break;
            }

        } while (choice != 9);

        System.out.println("Total: " + Student.count);
    }
}
}
