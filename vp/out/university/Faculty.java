package university;

import java.util.List;

public class Faculty {
	private String _name;
	private Employee _dean;
	private java.util.Vector<Institute> _institutes = new ArrayList<>();

	public Faculty(String aName, Employee aDean) {
		throw new UnsupportedOperationException();
	}

	public void addInstitute(Institute aInstitute) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Institute> getInstitutes() {
		throw new UnsupportedOperationException();
	}

	public String toString() {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this._name;
	}

	public Employee getDean() {
		return this._dean;
	}
}