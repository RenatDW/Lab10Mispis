package university;

import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchStaff {

    private List<Course> courses = new ArrayList<>();
    private ScheduleService scheduleService;
    private ReportService reportService;

    public Lecturer(String ssn, String name, String email, String researchArea) {
        super(ssn, name, email, researchArea);
        this.scheduleService = new ScheduleService();
        this.reportService = new ReportService();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void viewSchedule() {
        scheduleService.loadSchedule(this);
    }

    public void prepareTeachingMaterials(Course course) {
        course.addMaterial();
    }

    public void generateCourseReport(Course course) {
        reportService.createReport(course);
    }

    @Override
    public String toString() {
        return String.format("Lecturer{name='%s', researchArea='%s', courses=%d}", getName(), getResearchArea(), courses.size());
    }
}
