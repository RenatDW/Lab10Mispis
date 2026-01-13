package university;

public class ScheduleService {

    private Lecturer lecturer;

    public void loadSchedule(Lecturer lecturer) {
        this.lecturer = lecturer;
        System.out.println("Schedule loaded for lecturer: " + lecturer.getName());
    }

    /**
     * Print a minimal schedule summary for the lecturer.
     */
    public void printScheduleSummary() {
        if (lecturer == null) {
            System.out.println("No schedule loaded");
            return;
        }
        System.out.println("Schedule summary for " + lecturer.getName() + ": courses=" + lecturer.getCourses().size());
    }
}
