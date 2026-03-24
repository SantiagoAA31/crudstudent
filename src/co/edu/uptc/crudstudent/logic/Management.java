package co.edu.uptc.crudstudent.logic;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import co.edu.uptc.crudstudent.model.BaseClass;

public class Management<T extends BaseClass> {
	private List<T> listObject;

	public Management() {
		this.listObject = new ArrayList<>();
	}

	/** Inserta el objeto si no existe un registro con el mismo id de BaseClass. */
	public boolean insertObject(T object) {
		if (this.findObjectById(object.getId()) == null) {
			this.listObject.add(object);
			return true;
		}
		return false;
	}

	/** Busca por id de BaseClass. Devuelve null si no existe. */
	public T findObjectById(String id) {
		List<T> listFiltered = this.listObject.stream()
				.filter(t -> t.getId().equals(id))
				.collect(Collectors.toList());
		if (!listFiltered.isEmpty()) {
			return listFiltered.stream().findAny().get();
		}
		return null;
	}

	/** Devuelve el índice en el arraylist (-1 si no existe). */
	public int findIndexObjectById(String id) {
		for (int i = 0; i < this.listObject.size(); i++) {
			if (this.listObject.get(i).getId().equals(id)) {
				return i;
			}
		}
		return -1;
	}

	/** Reemplaza el objeto existente con el nuevo registro (mismo id). */
	public boolean updateObject(T newRecord) {
		int index = this.findIndexObjectById(newRecord.getId());
		if (index == -1) {
			return false;
		}
		this.listObject.set(index, newRecord);
		return true;
	}

	/** Elimina el objeto con el id dado. Devuelve true si fue eliminado. */
	public boolean deleteObject(String id) {
		int index = this.findIndexObjectById(id);
		if (index != -1) {
			this.listObject.remove(index);
			return true;
		}
		return false;
	}

	/** Devuelve la lista completa. */
	public List<T> getListObject() {
		return listObject;
	}
}

