import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Show All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Faculty: ");
                    String faculty = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    dao.addStudent(new Student(name, age, faculty, phone));
                    break;

                case 2:
                    List<Student> students = dao.getAllStudents();
                    for (Student s : students) {
                        System.out.println(
                                s.getId() + " | " +
                                        s.getName() + " | " +
                                        s.getAge() + " | " +
                                        s.getFaculty() + " | " +
                                        s.getPhone()
                        );
                    }
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Name: ");
                    String newName = sc.nextLine();
                    dao.updateStudent(id, newName);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int deleteId = sc.nextInt();
                    dao.deleteStudent(deleteId);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}