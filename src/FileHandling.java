import java.io.*;

public class FileHandling {
    File file = new File("src/students.txt");


    public void saveStudentDetails(Student studentObject){
       try(FileWriter fileWriter = new FileWriter(file, true)){
         fileWriter.write(studentObject.toCSVFormat());
         fileWriter.write("\n");
       }catch(IOException ioException){
           System.out.println(ioException.getMessage());
       }
    }


    public void loadStudentDetails(Admin admin){

        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(file))){

            String line;
            while((line = bufferedReader.readLine()) != null){

               String [] splittingStudentDetails = line.split(",");
               long id = Long.parseLong(splittingStudentDetails[0]);
                String inputName = splittingStudentDetails[1];
                int inputAge = Integer.parseInt(splittingStudentDetails[2]);
                String dept = splittingStudentDetails[3];
                float inputGPA = Float.parseFloat(splittingStudentDetails[4]);
                int inputLevel = Integer.parseInt(splittingStudentDetails[5]);
                String inputEmail = splittingStudentDetails[6];

                Student student = new Student(
                        id,
                        inputName,
                        inputAge,
                        dept,
                        inputGPA,
                        inputLevel,
                        inputEmail
                );

                if(!admin.hashMap.containsKey(id)){
                    admin.arrayList.add(student);
                    admin.hashMap.put(id, student);
                }

            }
            System.out.println("Students records loaded successfully!");

        }catch (IOException ioException){
            System.out.println(ioException.getMessage());
        }
    }


}
