package university;

import java.util.ArrayList;
import java.util.List;

public class Faculty {

    private String name;
    private Employee dean;
    private List<Institute> institutes = new ArrayList<>();

    public Faculty(String name, Employee dean) {
        this.name = name;
        this.dean = dean;
    }

    public String getName() {
        return name;
    }

    public Employee getDean() {
        return dean;
    }

    public void addInstitute(Institute institute) {
        if (!institutes.contains(institute)) {
            institutes.add(institute);
        }
    }

    public List<Institute> getInstitutes() {
        return institutes;
    }

    @Override
    public String toString() {
        return String.format("Faculty{name='%s', dean=%s, institutes=%d}", name, dean == null ? "<none>" : dean.getName(), institutes.size());
    }
}
