package university;

import java.util.List;

public class Institute {
	private String _name;
	private String _address;
	private java.util.Vector<ResearchStaff> _researchers = new ArrayList<>();

	public Institute(String aName, String aAddress) {
		throw new UnsupportedOperationException();
	}

	public void addResearcher(ResearchStaff aResearcher) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<ResearchStaff> getResearchers() {
		throw new UnsupportedOperationException();
	}

	public String toString() {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this._name;
	}

	public String getAddress() {
		return this._address;
	}
}