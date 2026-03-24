package co.edu.uptc.crudstudent.menu;

import java.util.Scanner;

import co.edu.uptc.crudstudent.logic.Management;
import co.edu.uptc.crudstudent.model.Subject;

public class SubjectMenu {

	private Management<Subject> management;
	private Scanner sc;

	public SubjectMenu(Management<Subject> management, Scanner sc) {
		this.management = management;
		this.sc = sc;
	}

	public void show() {
		int option = -1;
		do {
			System.out.println("""
					
					===== MENU ASIGNATURAS =====
					[1] Crear asignatura
					[2] Ver todas las asignaturas
					[3] Buscar asignatura por index
					[4] Salir al menu principal
					=============================""");
			System.out.print("Seleccione: ");
			option = Integer.parseInt(sc.nextLine().trim());

			switch (option) {
				case 1 -> createSubject();
				case 2 -> listAll();
				case 3 -> findById();
				case 4 -> System.out.println("Volviendo al menu principal...");
				default -> System.out.println("Opcion invalida.");
			}
		} while (option != 4);
	}

	private void createSubject() {
		System.out.println("\n-- Crear asignatura --");
		System.out.print("ID (BaseClass, unico): ");
		String id = sc.nextLine().trim();

		if (management.findObjectById(id) != null) {
			System.out.println("Ya existe una asignatura con ese ID.");
			return;
		}

		System.out.print("ID numerico de la asignatura: ");
		int subjectId = Integer.parseInt(sc.nextLine().trim());

		System.out.print("Nombre: ");
		String name = sc.nextLine().trim();

		System.out.print("Creditos: ");
		String credits = sc.nextLine().trim();

		System.out.print("Horas semanales: ");
		String hours = sc.nextLine().trim();

		System.out.print("Es catedratico? (s/n): ");
		boolean catedratic = sc.nextLine().trim().equalsIgnoreCase("s");

		Subject s = new Subject(id, subjectId, name, credits, hours, catedratic);
		management.insertObject(s);
		System.out.println("Asignatura creada: " + s);
	}

	private void listAll() {
		System.out.println("\n-- Lista de asignaturas disponibles --");
		if (management.getListObject().isEmpty()) {
			System.out.println("No hay asignaturas registradas.");
			return;
		}
		for (Subject s : management.getListObject()) {
			System.out.println(s);
		}
	}

	private void findById() {
		System.out.print("Ingrese el ID (BaseClass) de la asignatura: ");
		String id = sc.nextLine().trim();
		Subject s = management.findObjectById(id);
		if (s == null) {
			System.out.println("No se encontro la asignatura.");
		} else {
			System.out.println(s);
		}
	}

	public Management<Subject> getMgmt() {
		return management;
	}
}
