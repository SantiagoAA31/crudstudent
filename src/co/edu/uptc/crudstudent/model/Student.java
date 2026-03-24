package co.edu.uptc.crudstudent.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Student extends BaseClass {

	protected String firstName;
	protected String lastName;
	protected String career;
	protected String idNumber;
	protected Date admissionDate;
	protected List<Subject> subjectsList;

	public Student() {
		super();
		this.subjectsList = new ArrayList<>();
	}

	public Student(String id, String idNumber, String firstName, String lastName, String career, Date admissionDate) {
		super();
		this.id = id;
		this.idNumber = idNumber;
		this.firstName = firstName;
		this.lastName = lastName;
		this.career = career;
		this.admissionDate = admissionDate;
		this.subjectsList = new ArrayList<>();
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getCareer() {
		return career;
	}

	public void setCareer(String career) {
		this.career = career;
	}

	public Date getAdmissionDate() {
		return admissionDate;
	}

	public void setAdmissionDate(Date admissionDate) {
		this.admissionDate = admissionDate;
	}

	public String getIdNumber() {
		return idNumber;
	}

	public void setIdNumber(String idNumber) {
		this.idNumber = idNumber;
	}

	public List<Subject> getSubjectsList() {
		return subjectsList;
	}

	public void setSubjectsList(List<Subject> subjectsList) {
		this.subjectsList = subjectsList;
	}


	public boolean addSubject(Subject subject) {
		for (Subject s : subjectsList) {
			if (s.getId().equals(subject.getId())) {
				return false; 
			}
		}
		subjectsList.add(subject);
		return true;
	}

	@Override
	public String toString() {
		return "Estudiante index: " + id
				+ "\n Numero de identificación: " + idNumber
				+ "\n Nombre: " + firstName
				+ "\n Apellido: " + lastName
				+ "\n Carrera: " + career
				+ "\n Fecha de admision: " + admissionDate ;
	}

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