package university;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        // Build university structure
        Employee dean = new AdministrativeStaff("111-11-1111", "Dean Example", "dean@uni.edu");
        Faculty faculty = new Faculty("Engineering", dean);
        Institute inst = new Institute("Computer Science", "123 University St.");
        faculty.addInstitute(inst);

        University uni = new University();
        uni.addFaculty(faculty);

        // Create researcher and lecturer
        Lecturer lecturer = new Lecturer("222-22-2222", "Ivan Ivanov", "ivan@uni.edu", "Software Engineering");
        inst.addResearcher(lecturer);

        // Create project and assign hours
        Project proj = new Project("Compiler Research", LocalDate.of(2025,1,1), LocalDate.of(2026,12,31));
        lecturer.addProject(proj, 120);

        // Create and assign course
        Course course = new Course(101, "Software Engineering", 5);
        HeadOfDepartment hod = new HeadOfDepartment();
        hod.assignLecturerToCourse(lecturer, course);

        // Lecturer actions
        lecturer.prepareTeachingMaterials(course);
        lecturer.generateCourseReport(course);
        lecturer.viewSchedule();

        // Print some summary
        System.out.println("University faculties: " + uni.getFaculties().size());
        System.out.println("Number of employees (approx): " + uni.getNumberOfEmployees());
    }
}
