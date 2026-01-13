package university;

import java.time.LocalDate;

public class Project {

    private String name;
    private LocalDate startDate;
    private LocalDate endDate;

    public Project(String name, LocalDate startDate, LocalDate endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getName() {
        return name;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    @Override
    public String toString() {
        return String.format("Project{name='%s', start=%s, end=%s}", name, startDate, endDate);
    }
}
