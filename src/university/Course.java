package university;

public class Course {

    private int id;
    private String name;
    private int weeklyDuration;

    public Course(int id, String name, int weeklyDuration) {
        this.id = id;
        this.name = name;
        this.weeklyDuration = weeklyDuration;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getWeeklyDuration() {
        return weeklyDuration;
    }

    public void addMaterial() {
        System.out.println("Teaching material added for course: " + name);
    }

    @Override
    public String toString() {
        return String.format("Course{id=%d, name='%s', weeklyDuration=%d}", id, name, weeklyDuration);
    }
}
