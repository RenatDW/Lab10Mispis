package university;

import java.util.Map;
import java.util.List;

public class ResearchStaff extends Employee {
	private String _researchArea;
	private java.util.Vector<Institute> _institutes = new ArrayList<>();
	private java.util.Map<Project, Integer> _projectHours = new HashMap<>();

	public ResearchStaff(String aSsn, String aName, String aEmail, String aResearchArea) {
		throw new UnsupportedOperationException();
	}

	public void addInstitute(Institute aInstitute) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Institute> getInstitutes() {
		throw new UnsupportedOperationException();
	}

	public void addProject(Project aProject, int aHours) {
		throw new UnsupportedOperationException();
	}

	public String toString() {
		throw new UnsupportedOperationException();
	}

	public String getResearchArea() {
		return this._researchArea;
	}

	public java.util.Map<Project, Integer> getProjectHours() {
		return this._projectHours;
	}
}