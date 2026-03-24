package co.edu.uptc.crudstudent.run;

import java.util.Scanner;

import co.edu.uptc.crudstudent.logic.Management;
import co.edu.uptc.crudstudent.menu.GraduatedStudentMenu;
import co.edu.uptc.crudstudent.menu.StudentMenu;
import co.edu.uptc.crudstudent.menu.SubjectMenu;
import co.edu.uptc.crudstudent.model.GraduatedStudent;
import co.edu.uptc.crudstudent.model.Student;
import co.edu.uptc.crudstudent.model.Subject;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);


		Management<Student> studentManagement  = new Management<>();
		Management<GraduatedStudent> graduatedStudentManagement = new Management<>();
		Management<Subject> subjectManagement  = new Management<>();


		StudentMenu studentMenu  = new StudentMenu(studentManagement, subjectManagement, sc);
		GraduatedStudentMenu gradMenu    = new GraduatedStudentMenu(graduatedStudentManagement, subjectManagement, sc);
		SubjectMenu subjectMenu  = new SubjectMenu(subjectManagement, sc);


		int option = -1;
		do {
			System.out.println("""
					
					╔══════════════════════════════╗
					║      MENU PRINCIPAL          ║
					╠══════════════════════════════╣
					║  [1] CRUD Student            ║
					║  [2] CRUD GraduatedStudent   ║
					║  [3] CRUD Asignaturas        ║
					║  [4] Salir                   ║
					╚══════════════════════════════╝""");
			System.out.print("Seleccione una opcion: ");

			try {
				option = Integer.parseInt(sc.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Entrada invalida, ingrese un numero.");
				continue;
			}

			switch (option) {
				case 1 -> studentMenu.show();
				case 2 -> gradMenu.show();
				case 3 -> subjectMenu.show();
				case 4 -> System.out.println("Hasta luego!");
				default -> System.out.println("Opcion invalida, intente de nuevo.");
			}
		} while (option != 4);

		sc.close();
	}
}