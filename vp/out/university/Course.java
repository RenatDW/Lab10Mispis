package university;

public class Course {
	private int _id;
	private String _name;
	private int _weeklyDuration;

	public void addMaterial() {
		throw new UnsupportedOperationException();
	}

	public Course(int aId, String aName, int aWeeklyDuration) {
		throw new UnsupportedOperationException();
	}

	public String toString() {
		throw new UnsupportedOperationException();
	}

	public int getId() {
		return this._id;
	}

	public String getName() {
		return this._name;
	}

	public int getWeeklyDuration() {
		return this._weeklyDuration;
	}
}