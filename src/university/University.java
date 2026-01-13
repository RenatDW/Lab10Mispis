package university;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class University {

    private List<Faculty> faculties = new ArrayList<>();

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    public List<Faculty> getFaculties() {
        return faculties;
    }

    public int getNumberOfEmployees() {
        // Count unique employees: deans + researchers + administrative (if stored elsewhere)
        Set<String> ssns = new HashSet<>();
        for (Faculty f : faculties) {
            if (f.getDean() != null) ssns.add(f.getDean().getSsn());
            for (Institute i : f.getInstitutes()) {
                for (ResearchStaff r : i.getResearchers()) {
                    ssns.add(r.getSsn());
                }
            }
        }
        return ssns.size();
    }

    /**
     * Return a brief textual summary of the university contents.
     */
    @Override
    public String toString() {
        return String.format("University{faculties=%d}", faculties.size());
    }
}
