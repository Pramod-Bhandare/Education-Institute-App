package Projects.MultiThread;

public class Student extends Thread{
    String name;
    EducationInstitute institute;
    public Student(String name, EducationInstitute institute){
        this.name = name;
        this.institute = institute;
    }

    void viewCoursesAndFees(){
        System.out.println("Available courses!");

        for(Course c : institute.getCourses()){
            System.out.println(c);
        }

    }
    void viewOffers(){
        System.out.println("available Offers!!");
        for(Offer o : institute.getOffer()){
            System.out.println(o.getOfferText());
        }
    }
    void enrollInCourse(int courseId){
        institute.enrollStudentInCourse(courseId, name);
    }
    public void run(){
        viewCoursesAndFees();
        viewOffers();
        enrollInCourse(102);
    }
}
