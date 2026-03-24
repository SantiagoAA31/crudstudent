package co.edu.uptc.crudstudent.menu;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import co.edu.uptc.crudstudent.logic.Management;
import co.edu.uptc.crudstudent.model.Student;
import co.edu.uptc.crudstudent.model.Subject;

public class StudentMenu {

	private Management<Student> management;
	private Management<Subject> subjectManagement;
	private Scanner sc;
	private static final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy");

	public StudentMenu(Management<Student> management, Management<Subject> subjectMgmt, Scanner sc) {
		this.management = management;
		this.subjectManagement = subjectMgmt;
		this.sc = sc;
	}

	public void show() {
		int option = -1;
		do {
			System.out.println("""
					
					===== MENU STUDENT =====
					[1] Ingresar estudiante
					[2] Buscar por numero de identificacion 
					[3] Buscar por index
					[4] Eliminar estudiante
					[5] Mostrar todos los estudiantes
					[6] Actualizar estudiante
					[7] Asignar asignatura(s)
					[8] Salir al menu principal
					==============================""");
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
		System.out.println("\n-- Ingresar Estudiante --");
		System.out.print("Index : ");
		String id = sc.nextLine().trim();
		if (management.findObjectById(id) != null) {
			System.out.println("Ya existe un estudiante con ese ID.");
			return;
		}
		System.out.print("Numero de documento de identdad: ");
		String idNumber = sc.nextLine().trim();
		System.out.print("Nombre: ");
		String firstName = sc.nextLine().trim();
		System.out.print("Apellido: ");
		String lastName = sc.nextLine().trim();
		System.out.print("Carrera: ");
		String career = sc.nextLine().trim();
		Date admissionDate = readDate("Fecha de admision (d/m/y): ");

		Student s = new Student(id, idNumber, firstName, lastName, career, admissionDate);
		management.insertObject(s);
		System.out.println("Estudiante registrado: " + s);
	}

	private void findByIdNumber() {
		System.out.print("Numero de identificacion que desea buscar: ");
		String idNumber = sc.nextLine().trim();
		Student found = null;
		for (Student s : management.getListObject()) {
			if (s.getIdNumber().equals(idNumber)) {
				found = s;
				break;
			}
		}
		if (found == null) {
			System.out.println("No se encontro ningún estudiante con ese numero de identificacion.");
		} else {
			System.out.println(found);
		}
	}

	private void findByBaseId() {
		System.out.print("Index que desea buscar: ");
		String id = sc.nextLine().trim();
		Student s = management.findObjectById(id);
		if (s == null) {
			System.out.println("No se encontro el estudiante.");
		} else {
			System.out.println(s.toStringConAsignaturas());
		}
	}

	private void delete() {
		System.out.print("Index del estudiante a eliminar: ");
		String id = sc.nextLine().trim();
		if (management.deleteObject(id)) {
			System.out.println("Estudiante eliminado correctamente.");
		} else {
			System.out.println("No se encontro el estudiante.");
		}
	}

	private void listAll() {
		System.out.println("\n-- Lista de Estudiantes --");
		if (management.getListObject().isEmpty()) {
			System.out.println("No hay estudiantes registrados.");
			return;
		}
		for (Student s : management.getListObject()) {
			System.out.println(s);
		}
	}
	private void update() {
		System.out.print("Index del estudiante a actualizar: ");
		String id = sc.nextLine().trim();
		Student s = management.findObjectById(id);
		if (s == null) {
			System.out.println("No se encontro el estudiante.");
			return;
		}
		System.out.println("Estudiante encontrado: " + s);

		int attr = -1;
		do {
			System.out.println("""
					
					-- Que atributo desea actualizar? --
					[1] Nombre
					[2] Apellido
					[3] Carrera
					[4] Numero de identificacion
					[5] Fecha de admision
					[6] Cancelar""");
			System.out.print("Seleccione: ");
			attr = Integer.parseInt(sc.nextLine().trim());

			switch (attr) {
				case 1 -> { System.out.print("Nuevo nombre: "); s.setFirstName(sc.nextLine().trim()); }
				case 2 -> { System.out.print("Nuevo apellido: "); s.setLastName(sc.nextLine().trim()); }
				case 3 -> { System.out.print("Nueva carrera: "); s.setCareer(sc.nextLine().trim()); }
				case 4 -> { System.out.print("Nuevo Numero de identificacion: "); s.setIdNumber(sc.nextLine().trim()); }
				case 5 -> s.setAdmissionDate(readDate("Nueva fecha de admision (d/m/y): "));
				case 6 -> System.out.println("Actualizacion cancelada.");
				default -> System.out.println("Opcion invalida.");
			}
		} while (attr < 1 || attr > 6);

		if (attr != 6) {
			management.updateObject(s);
			System.out.println("Estudiante actualizado: " + s);
		}
	}

	private void assignSubjects() {
		System.out.print("Index del estudiante: ");
		String studentId = sc.nextLine().trim();
		Student student = management.findObjectById(studentId);
		if (student == null) {
			System.out.println("No se encontro el estudiante.");
			return;
		}
		System.out.println("Estudiante: " + student);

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
			System.out.print("Index de la asignatura a asociar: ");
			String subjectId = sc.nextLine().trim();
			Subject subject = subjectManagement.findObjectById(subjectId);
			if (subject == null) {
				System.out.println("No se encontro la asignatura.");
			} else {
				if (student.addSubject(subject)) {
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