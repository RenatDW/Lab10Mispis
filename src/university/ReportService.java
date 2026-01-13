package university;

public class ReportService {

    private Course course;

    public void createReport(Course course) {
        this.course = course;
        System.out.println("Generating report for course: " + course.getName());
    }

    /**
     * Simple report creation placeholder — prints a short summary.
     */
    public void createDetailedReport(Course course) {
        System.out.println("Report -> " + course);
    }
}
