package university;

public class HeadOfDepartment {

    public void assignLecturerToCourse(Lecturer lecturer, Course course) {
        lecturer.addCourse(course);
        System.out.println("Lecturer " + lecturer.getName() + " assigned to course " + course.getName());
    }

    public void approveStudyPlan() {
        System.out.println("Study plan approved");
    }
}
