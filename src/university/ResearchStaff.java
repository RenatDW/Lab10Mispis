package university;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResearchStaff extends Employee {

    private String researchArea;
    private List<Institute> institutes = new ArrayList<>();
    private Map<Project, Integer> projectHours = new HashMap<>();

    public ResearchStaff(String ssn, String name, String email, String researchArea) {
        super(ssn, name, email);
        this.researchArea = researchArea;
    }

    public String getResearchArea() {
        return researchArea;
    }

    public void addInstitute(Institute institute) {
        if (!institutes.contains(institute)) {
            institutes.add(institute);
            institute.addResearcher(this);
        }
    }

    public List<Institute> getInstitutes() {
        return institutes;
    }

    public void addProject(Project project, int hours) {
        projectHours.put(project, hours);
    }

    public Map<Project, Integer> getProjectHours() {
        return projectHours;
    }

    @Override
    public String toString() {
        return String.format("ResearchStaff{name='%s', researchArea='%s'}", getName(), researchArea);
    }
}
