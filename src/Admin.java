import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Admin {
    ArrayList <Student>  arrayList = new ArrayList<>();
    HashMap <Long, Student> hashMap = new HashMap<>();

    FileHandling fileHandling = new FileHandling();

    long id;
    String inputName;
    int inputAge;
    String dept;
    float inputGPA;
    int  inputLevel;
    String inputEmail;
    Scanner scanner = new Scanner(System.in);
    double average = 0;



    public boolean getDetailsFromUser() {
        System.out.println("Enter Student ID: ");
        id = scanner.nextLong();
        scanner.nextLine();
        if (hashMap.containsKey(id)) {
            System.out.println("Student ID already existed, try again!");
            return false;
        }

        System.out.println("Enter Student Name: ");
        inputName = scanner.nextLine();


        System.out.println("Enter Student Age: ");
        inputAge = scanner.nextInt();
        scanner.nextLine();
        if (inputAge < 0) {
            System.err.println("Age cannot be negative");
            return false;
        }
        System.out.println("Enter Student Department: ");
        dept = scanner.nextLine();

        System.out.println("Enter Student GPA: ");
        inputGPA = scanner.nextFloat();
        scanner.nextLine();
        if (inputGPA <= 0 || inputGPA > 5) {
            System.err.println("GPA not valid!!!");
            return false;
        }

        System.out.println("Enter Student Level: ");
        inputLevel = scanner.nextInt();
        scanner.nextLine();

        while (true) {
            System.out.println("Enter Student Email:");
            inputEmail = scanner.nextLine();

            if (inputEmail.contains("@") && inputEmail.contains(".")) {
                break;

            } else {
                System.err.println("Invalid Email!");

            }


        }
        System.out.println("Details collected successfully...");
        return true;

    }




       public void createStudent() {


                 Student studentObject = new Student(id, inputName,
                         inputAge, dept, inputGPA, inputLevel, inputEmail);

                 arrayList.add(studentObject);
                 hashMap.put(id, studentObject);

                 fileHandling.saveStudentDetails(studentObject);

                 System.out.println("Student successfully added. ");

             }

              public void viewAllStudents(){

                  if (arrayList.isEmpty()){
                      System.out.println("No student found!");
                      return;
                  }
                  for(Student studentInArray : arrayList){


                      System.out.println(studentInArray + "\n=============================" );

                  }

                 }
                 public void searchStudent(long studentIdToSearch){
                         if(hashMap.containsKey(studentIdToSearch)){
                             hashMap.get(studentIdToSearch);

                             System.out.println(hashMap.get(studentIdToSearch));

                         }else {
                             System.out.println("No record found!");
                             return;
                         }

                 }


                 public void updateStudentRecord(long studentID){

                      Student studentIDToBeUpdated = hashMap.get(studentID);

                      if(studentIDToBeUpdated == null){
                          System.out.println("Student not found!");
                          return;
                      }else{

                          System.out.println("What do you want to update?: ");
                          System.out.println("1. Name");
                          System.out.println("2. Email");
                          System.out.println("3. Department");
                          System.out.println("4. GPA");

                          int whatToUpdate = scanner.nextInt();
                          scanner.nextLine();


                          switch (whatToUpdate){
                              case 1:
                                  System.out.println("New Name: ");
                                  String newName = scanner.nextLine();
                                 studentIDToBeUpdated.setName(newName);

                                 break;

                              case 2:
                                  System.out.println("New Email: ");
                                  String newEmail = scanner.nextLine();
                                  studentIDToBeUpdated.setEmail(newEmail);
                                  break;

                              case 3:
                                  System.out.println("New Department: ");
                                  String newDept = scanner.nextLine();
                                  studentIDToBeUpdated.setDepartment(newDept);
                                 break;

                              case 4:
                                  System.out.println("New GPA: ");
                                  float newGPA = scanner.nextFloat();
                                  studentIDToBeUpdated.setGPA(newGPA);
                                 break;

                              default:
                                  System.err.println("Invalid Option, please try again!");
                                  return;
                          }
                          System.out.println("Student information updated successfully!");
                      }



                 }

                 public void deleteStudent(long studentIDToDelete){
                     Student student = hashMap.get(studentIDToDelete);
                     if(student == null){
                         System.out.println("Student not found");
                         return;
                     }
                     System.out.println("Are you sure?" +
                             "\n Yes/No");
                     String userConfirmation = scanner.nextLine();
                     if(userConfirmation .equalsIgnoreCase("yes")){
                     arrayList.remove(student);
                     hashMap.remove(studentIDToDelete);

                     System.out.println("Student deleted successfully");
                 }  else{
        System.out.println("Deletion operation cancelled.");
    }

                 }



                 public void displayStatistics(){
                     System.out.println("Total Students: " + arrayList.size());
                     if(arrayList.isEmpty()){
                         System.out.println("No students found.");
                         return;
                     }

                   Student lowestStudent = arrayList.get(0);
                   Student highestStudent = arrayList.get(0);
                     double total = 0;

                   for(Student array : arrayList){
                       if(array.getGPA() < lowestStudent.getGPA()){

                           lowestStudent = array;


                       }

                       if(array.getGPA() > highestStudent.getGPA()){
                           highestStudent =  array;

                       }

                     total +=array.getGPA();

                     average = total / arrayList.size();

                 }
                     System.out.println("Lowest GPA: " + lowestStudent);
                     System.out.println("Average GPA: " + average);
                     System.out.println("Highest GPA: " + highestStudent);

                 }




                     }







