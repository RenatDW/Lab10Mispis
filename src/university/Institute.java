package university;

import java.util.ArrayList;
import java.util.List;

public class Institute {

    private String name;
    private String address;
    private List<ResearchStaff> researchers = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void addResearcher(ResearchStaff researcher) {
        if (!researchers.contains(researcher)) {
            researchers.add(researcher);
        }
    }

    public List<ResearchStaff> getResearchers() {
        return researchers;
    }

    @Override
    public String toString() {
        return String.format("Institute{name='%s', address='%s', researchers=%d}", name, address, researchers.size());
    }
}
