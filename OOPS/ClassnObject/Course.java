public class Course {
    String courseName;
    String instructor;

    Course(String courseName, String instructor)
    {
        this.courseName = courseName;
        this.instructor = instructor;
    }
    
    Course(Course otherCourse)
    {
        this.courseName = otherCourse.courseName;
        this.instructor = otherCourse.instructor;
    }

    void displayCourse()
    {
        System.out.println("Course Name:"+courseName+" "+"Instructor:"+instructor); 
    }

    public static void main(String[] args)
    {
        Course courseObject = new Course("CCND","Sujata Kadu");
        Course courseObject2 = new Course(courseObject);
        courseObject.displayCourse();
        courseObject2.displayCourse();
    }
}