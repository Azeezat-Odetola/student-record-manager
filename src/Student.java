public class Student {

    private long studentId;
    private String name;
    private int age;
    private String department;
    private float GPA;
    private int level;
    private String email;


    public Student(long studentId, String name, int age, String department, float GPA, int level, String email) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.department = department;
        this.GPA = GPA;
        this.level = level;
        this.email = email;
    }


    public long getStudentId() {
        return studentId;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public float getGPA() {
        return GPA;
    }

    public void setGPA(float GPA) {
        this.GPA = GPA;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", department='" + department + '\'' +
                ", GPA=" + GPA +
                ", level=" + level +
                ", email='" + email + '\'' +
                '}';
    }
    public String toCSVFormat(){

        return studentId + "," +
                name + "," +
                age + "," +
                department + "," +
                GPA + "," +
                level + "," +
                email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
