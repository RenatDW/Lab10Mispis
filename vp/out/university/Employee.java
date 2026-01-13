package university;

/**
 * Base class for all university employees.
 */
public abstract class Employee {
	private String _ssn;
	private String _name;
	private String _email;

	public Employee(String aSsn, String aName, String aEmail) {
		throw new UnsupportedOperationException();
	}

	public String toString() {
		throw new UnsupportedOperationException();
	}

	public boolean equals(Object aO) {
		throw new UnsupportedOperationException();
	}

	public int hashCode() {
		throw new UnsupportedOperationException();
	}

	public String getSsn() {
		return this._ssn;
	}

	public String getName() {
		return this._name;
	}

	public String getEmail() {
		return this._email;
	}
}