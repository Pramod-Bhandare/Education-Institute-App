package Projects.MultiThread;

public class EducationInstitute {
    private Course[] courses;
    private Offer[] offer;

    public EducationInstitute(){
        courses = new Course[]{
                new Course(101, "Java", 30000.00),
                new Course(102, "Python", 25000.00),
                new Course(103, "Oracle", 20000.00)
        };
        offer = new Offer[]{
                new Offer("Dashera Offer 10% !!! Only Two Days Ramaining"),
                new Offer("Diwali Offer 15%!!! 10 Days Remaining!!")
        };
    }
    public Course[] getCourses(){
        return courses;
    }
    public Offer[] getOffer(){
        return offer;
    }
    void enrollStudentInCourse(int courseId, String studentName){
        boolean found = false;
        for(Course v : courses){
            if(v.getCourseId() == courseId){
                found = true;
                System.out.println(studentName+" has Enrolled this course "+ v.getCourseName());
            }
            break;
        }
        if(!found){
            System.out.println("Course with Id: " + courseId+" not Fount!!!");
        }
    }
}
