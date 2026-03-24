package co.edu.uptc.crudstudent.model;
 
import java.util.Date;
 
public class GraduatedStudent extends Student {
 
	private String researchArea;
	private String thesisTitle;
	private String advisorName;
	private int semester;
 
	public GraduatedStudent() {
		super();
	}
 

	public GraduatedStudent(String id, String idNumber, String firstName, String lastName,
			String career, Date admissionDate,
			String researchArea, String thesisTitle, String advisorName, int semester) {
		super(id, idNumber, firstName, lastName, career, admissionDate);
		this.researchArea = researchArea;
		this.thesisTitle  = thesisTitle;
		this.advisorName  = advisorName;
		this.semester     = semester;
	}
 
	public String getResearchArea() { return researchArea; }
	public void setResearchArea(String researchArea) { this.researchArea = researchArea; }
 
	public String getThesisTitle() { return thesisTitle; }
	public void setThesisTitle(String thesisTitle) { this.thesisTitle = thesisTitle; }
 
	public String getAdvisorName() { return advisorName; }
	public void setAdvisorName(String advisorName) { this.advisorName = advisorName; }
 
	public int getSemester() { return semester; }
	public void setSemester(int semester) { this.semester = semester; }
 
	@Override
	public String toString() {
		return "GraduatedStudent index: " + id
				+ "\n Numero de identificacion: " + idNumber
				+ "\n Nombre: " + firstName
				+ "\n Apellido: " + lastName
				+ "\n Carrera: " + career
				+ "\n Fecha de admision: " + admissionDate
				+ "\n Area de investigacion: " + researchArea
				+ "\n Titulo tesis: " + thesisTitle
				+ "\n Asesor: " + advisorName
				+ "\n Semestre: " + semester + "]";
	}
 
	@Override
	public String toStringConAsignaturas() {
		StringBuilder sb = new StringBuilder(toString());
		sb.append("\n  Asignaturas asociadas:");
		if (subjectsList == null || subjectsList.isEmpty()) {
			sb.append("\n    (Ninguna)");
		} else {
			for (Subject s : subjectsList) {
				sb.append("\n    - ").append(s.toString());
			}
		}
		return sb.toString();
	}
}