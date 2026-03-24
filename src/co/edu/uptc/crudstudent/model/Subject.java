package co.edu.uptc.crudstudent.model;

public class Subject extends BaseClass {
	protected int subjectId;
	protected String subjectName;
	protected String numberCredits;
	protected String weeklyHours;
	protected boolean catedratic;

	public Subject() {
		super();
	}

	public Subject(String id, int subjectId, String subjectName, String numberCredits, String weeklyHours,
			boolean catedratic) {
		super();
		this.id = id;
		this.subjectId = subjectId;
		this.subjectName = subjectName;
		this.numberCredits = numberCredits;
		this.weeklyHours = weeklyHours;
		this.catedratic = catedratic;
	}

	public int getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(int subjectId) {
		this.subjectId = subjectId;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	public String getNumberCredits() {
		return numberCredits;
	}

	public void setNumberCredits(String numberCredits) {
		this.numberCredits = numberCredits;
	}

	public String getWeeklyHours() {
		return weeklyHours;
	}

	public void setWeeklyHours(String weeklyHours) {
		this.weeklyHours = weeklyHours;
	}

	public boolean isCatedratic() {
		return catedratic;
	}

	public void setCatedratic(boolean catedratic) {
		this.catedratic = catedratic;
	}

	@Override
	public String toString() {
		return "Index de la asignatura: " + id + 
				"\n Id de la asignatura: " + subjectId +
				"\n Nombre" + subjectName+ 
				"\n Creditos que da la asignatura: " + numberCredits + 
				"\n Horas semanales: " + weeklyHours + 
				"\n Es materia catedratica: " + catedratic
				+ "]";
	}
}