package Projects.MultiThread;

public class EducationInstituteApp {
    public static void main(String[] args){
        EducationInstitute obj = new EducationInstitute();
        Student s1 = new Student("Virat", obj);
        Student s2 = new Student("Dhoni", obj);
        s1.start();
        s2.start();
    }
}
