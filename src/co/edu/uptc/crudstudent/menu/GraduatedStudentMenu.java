package co.edu.uptc.crudstudent.menu;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import co.edu.uptc.crudstudent.logic.Management;
import co.edu.uptc.crudstudent.model.GraduatedStudent;
import co.edu.uptc.crudstudent.model.Subject;

public class GraduatedStudentMenu {

	private Management<GraduatedStudent> management;
	private Management<Subject> subjectManagement;
	private Scanner sc;
	private static final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy");

	public GraduatedStudentMenu(Management<GraduatedStudent> mgmt, Management<Subject> subjectMgmt, Scanner sc) {
		this.management = mgmt;
		this.subjectManagement = subjectMgmt;
		this.sc = sc;
	}

	public void show() {
		int option = -1;
		do {
			System.out.println("""
					
					===== MENU GRADUATED STUDENT =====
					[1] Ingresar estudiante graduado
					[2] Buscar por numero de identificacion
					[3] Buscar por index
					[4] Eliminar estudiante graduado
					[5] Mostrar todos los estudiantes graduados
					[6] Actualizar estudiante graduado
					[7] Asignar asignatura(s)
					[8] Salir al menu principal
					========================================""");
			System.out.print("Seleccione: ");
			option = Integer.parseInt(sc.nextLine().trim());

			switch (option) {
				case 1 -> insert();
				case 2 -> findByIdNumber();
				case 3 -> findByBaseId();
				case 4 -> delete();
				case 5 -> listAll();
				case 6 -> update();
				case 7 -> assignSubjects();
				case 8 -> System.out.println("Volviendo al menu principal...");
				default -> System.out.println("Opcion invalida.");
			}
		} while (option != 8);
	}

	private void insert() {
		System.out.println("\n-- Ingresar Estudiante Graduado --");
		System.out.print("ID (BaseClass, unico): ");
		String id = sc.nextLine().trim();
		if (management.findObjectById(id) != null) {
			System.out.println("Ya existe un estudiante graduado con ese ID.");
			return;
		}
		System.out.print("Nro. de identificacion: ");
		String idNumber = sc.nextLine().trim();
		System.out.print("Nombre: ");
		String firstName = sc.nextLine().trim();
		System.out.print("Apellido: ");
		String lastName = sc.nextLine().trim();
		System.out.print("Carrera: ");
		String career = sc.nextLine().trim();
		Date admissionDate = readDate("Fecha de admision (dd/MM/yyyy): ");
		System.out.print("Area de investigacion: ");
		String researchArea = sc.nextLine().trim();
		System.out.print("Titulo de la tesis: ");
		String thesisTitle = sc.nextLine().trim();
		System.out.print("Nombre del asesor: ");
		String advisorName = sc.nextLine().trim();
		System.out.print("Semestre: ");
		int semester = Integer.parseInt(sc.nextLine().trim());

		GraduatedStudent gs = new GraduatedStudent(id, idNumber, firstName, lastName, career, admissionDate,
				researchArea, thesisTitle, advisorName, semester);
		management.insertObject(gs);
		System.out.println("Estudiante graduado registrado: " + gs);
	}

	private void findByIdNumber() {
		System.out.print("Nro. de identificacion: ");
		String idNumber = sc.nextLine().trim();
		GraduatedStudent found = null;
		for (GraduatedStudent gs : management.getListObject()) {
			if (gs.getIdNumber().equals(idNumber)) {
				found = gs;
				break;
			}
		}
		if (found == null) {
			System.out.println("No se encontro ningun estudiante graduado con ese numero de identificacion.");
		} else {
			System.out.println(found);
		}
	}

	private void findByBaseId() {
		System.out.print("ID (BaseClass): ");
		String id = sc.nextLine().trim();
		GraduatedStudent gs = management.findObjectById(id);
		if (gs == null) {
			System.out.println("No se encontro el estudiante graduado.");
		} else {
			System.out.println(gs.toStringConAsignaturas());
		}
	}

	private void delete() {
		System.out.print("ID (BaseClass) del estudiante graduado a eliminar: ");
		String id = sc.nextLine().trim();
		if (management.deleteObject(id)) {
			System.out.println("Estudiante graduado eliminado correctamente.");
		} else {
			System.out.println("No se encontro el estudiante graduado.");
		}
	}

	private void listAll() {
		System.out.println("\n-- Lista de Estudiantes Graduados --");
		if (management.getListObject().isEmpty()) {
			System.out.println("No hay estudiantes graduados registrados.");
			return;
		}
		for (GraduatedStudent gs : management.getListObject()) {
			System.out.println(gs);
		}
	}

	private void update() {
		System.out.print("ID (BaseClass) del estudiante graduado a actualizar: ");
		String id = sc.nextLine().trim();
		GraduatedStudent gs = management.findObjectById(id);
		if (gs == null) {
			System.out.println("No se encontro el estudiante graduado.");
			return;
		}
		System.out.println("Estudiante graduado encontrado: " + gs);

		int attr = -1;
		do {
			System.out.println("""
					
					-- Que atributo desea actualizar? --
					[1]  Nombre
					[2]  Apellido
					[3]  Carrera
					[4]  Nro. de identificacion
					[5]  Fecha de admision
					[6]  Area de investigacion
					[7]  Titulo de la tesis
					[8]  Nombre del asesor
					[9]  Semestre
					[10] Cancelar""");
			System.out.print("Seleccione: ");
			attr = Integer.parseInt(sc.nextLine().trim());

			switch (attr) {
				case 1  -> { System.out.print("Nuevo nombre: ");               gs.setFirstName(sc.nextLine().trim()); }
				case 2  -> { System.out.print("Nuevo apellido: ");              gs.setLastName(sc.nextLine().trim()); }
				case 3  -> { System.out.print("Nueva carrera: ");               gs.setCareer(sc.nextLine().trim()); }
				case 4  -> { System.out.print("Nuevo Nro. de identificacion: ");gs.setIdNumber(sc.nextLine().trim()); }
				case 5  -> gs.setAdmissionDate(readDate("Nueva fecha de admision (dd/MM/yyyy): "));
				case 6  -> { System.out.print("Nueva area de investigacion: "); gs.setResearchArea(sc.nextLine().trim()); }
				case 7  -> { System.out.print("Nuevo titulo de tesis: ");       gs.setThesisTitle(sc.nextLine().trim()); }
				case 8  -> { System.out.print("Nuevo nombre del asesor: ");     gs.setAdvisorName(sc.nextLine().trim()); }
				case 9  -> { System.out.print("Nuevo semestre: ");              gs.setSemester(Integer.parseInt(sc.nextLine().trim())); }
				case 10 -> System.out.println("Actualizacion cancelada.");
				default -> System.out.println("Opcion invalida.");
			}
		} while (attr < 1 || attr > 10);

		if (attr != 10) {
			management.updateObject(gs);
			System.out.println("Estudiante graduado actualizado: " + gs);
		}
	}

	private void assignSubjects() {
		System.out.print("ID (BaseClass) del estudiante graduado: ");
		String gsId = sc.nextLine().trim();
		GraduatedStudent gs = management.findObjectById(gsId);
		if (gs == null) {
			System.out.println("No se encontro el estudiante graduado.");
			return;
		}
		System.out.println("Estudiante: " + gs);

		if (subjectManagement.getListObject().isEmpty()) {
			System.out.println("No hay asignaturas disponibles. Cree asignaturas primero.");
			return;
		}

		System.out.println("\nAsignaturas disponibles:");
		for (Subject sub : subjectManagement.getListObject()) {
			System.out.println("  " + sub);
		}

		String continuar = "s";
		while (continuar.equalsIgnoreCase("s")) {
			System.out.print("ID (BaseClass) de la asignatura a asociar: ");
			String subjectId = sc.nextLine().trim();
			Subject subject = subjectManagement.findObjectById(subjectId);
			if (subject == null) {
				System.out.println("No se encontro la asignatura.");
			} else {
				if (gs.addSubject(subject)) {
					System.out.println("Asignatura '" + subject.getSubjectName() + "' asociada correctamente.");
				} else {
					System.out.println("El estudiante ya tiene asociada esa asignatura.");
				}
			}
			System.out.print("Desea asociar otra asignatura? (s/n): ");
			continuar = sc.nextLine().trim();
		}
	}

	private Date readDate(String prompt) {
		while (true) {
			System.out.print(prompt);
			try {
				return SDF.parse(sc.nextLine().trim());
			} catch (ParseException e) {
				System.out.println("Formato invalido. Use dd/MM/yyyy.");
			}
		}
	}
}