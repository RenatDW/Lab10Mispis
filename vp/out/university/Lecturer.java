package university;

import java.util.List;

public class Lecturer extends ResearchStaff {
	private ScheduleService _scheduleService;
	private ReportService _reportService;
	private java.util.Vector<Course> _courses = new ArrayList<>();

	public void viewSchedule() {
		throw new UnsupportedOperationException();
	}

	public void prepareTeachingMaterials(Course aCourse) {
		throw new UnsupportedOperationException();
	}

	public void generateCourseReport(Course aCourse) {
		throw new UnsupportedOperationException();
	}

	public Lecturer(String aSsn, String aName, String aEmail, String aResearchArea) {
		throw new UnsupportedOperationException();
	}

	public void addCourse(Course aCourse) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Course> getCourses() {
		throw new UnsupportedOperationException();
	}

	public String toString() {
		throw new UnsupportedOperationException();
	}
}