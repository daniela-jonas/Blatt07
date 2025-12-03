package h3;

public class Mensch {
	public String name;
	public int gebJahr;
	public int alter;
	
	public void setName(String newName) {
		name = newName;
	}

	public void setGebJahr(int jahr) {
		gebJahr = jahr;
	}

	public void setAlter() {
		String jahrString = Integer.toString(gebJahr);
		if (jahrString.length() != 4) {
			System.out.println("Das Geburtsjahr muss genau 4-stellig sein!");
			alter = -1;
		}
		else {
		alter = 2025 - gebJahr;
		}
	}

	public String getName() {
		return name;
	}

	public int getGebJahr() {
		return gebJahr;
	}

	public int getAlter() {
		return alter;
	}


}
