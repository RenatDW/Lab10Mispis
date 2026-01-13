package university;

import java.time.LocalDate;

public class Project {
	private String _name;
	private LocalDate _startDate;
	private LocalDate _endDate;

	public Project(String aName, LocalDate aStartDate, LocalDate aEndDate) {
		throw new UnsupportedOperationException();
	}

	public String toString() {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this._name;
	}

	public LocalDate getStartDate() {
		return this._startDate;
	}

	public LocalDate getEndDate() {
		return this._endDate;
	}
}