import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        boolean isRunning = true;
        Scanner scanner = new Scanner(System.in);
        Admin admin = new Admin();
        FileHandling fileObject = new FileHandling();
        fileObject.loadStudentDetails(admin);


        System.out.println("=====================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("=====================================");
        System.out.println("""
                Welcome!\
                
                This application allows you to:
                - Add student records
                - View all students
                - Search for a student
                - Update student information
                - Delete student records
                - View statistics
                ==========================================""");



        while (isRunning) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Display Statistics");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    boolean details = admin.getDetailsFromUser();
                   if(details){
                       admin.createStudent();
                   }
                    break;

                case 2:
                    admin.viewAllStudents();
                    break;

                case 3:
                    System.out.println("Enter student ID: ");
                    long studentIDInput = scanner.nextInt();
                    scanner.nextLine();

                    admin.searchStudent(studentIDInput);
                    break;

                case 4:
                    System.out.println("Enter student ID: ");
                    long studentIDUpdate = scanner.nextInt();
                    scanner.nextLine();
                    admin.updateStudentRecord(studentIDUpdate);
                    break;

                case 5:
                    System.out.println("Enter student ID: ");
                    long studentIDDelete = scanner.nextInt();
                    scanner.nextLine();
                    admin.deleteStudent(studentIDDelete);
                    break;

                case 6:
                    admin.displayStatistics();
                    break;


                case 7:
                    isRunning = false;
                    System.out.println("Thank you for using the Student Management System!");
                    return;


                default:
                    System.out.println("Invalid Option!");
                    break;






            }

        }
    }}





