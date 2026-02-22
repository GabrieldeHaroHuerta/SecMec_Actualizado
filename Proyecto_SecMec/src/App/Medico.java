package App;

/**
 * Clase que representa un Médico en el hospital, que
 * extiende de la clase PersonalSanitario.
 */
public class Medico extends PersonalSanitario {
	private Especialidad especialidad;
	
	/**
	 * Constructor público para el médico que incluye
	 * parámetros para el PersonalSanitario y el Usuario.
	 * @param nombre : Nombre del usuario.
	 * @param dni : DNI del usuario.
	 * @param email : Email del usuario.
	 * @param direccion : Dirección del usuario.
	 * @param username : Apodo del ususario.
	 * @param passwordHash : Hash de la contraseña del usuario.
	 * @param salt : Salt de la contraseña del usuario.
	 * @param numeroColegiado : Número de colegiado del personal sanitario.
	 * @param especialidad : Especialidad del médico.
	 */
	public Medico(String nombre, String dni, String email, String direccion,
			String username, String passwordHash, String salt, String numeroColegiado, Especialidad especialidad)
	{
		super(nombre, dni, email, direccion, username, passwordHash, salt, numeroColegiado);
		this.especialidad = especialidad;
	}
	
	/**
	 * Enum que enumera las especialidades presentes en el hospital.
	 */
	public enum Especialidad {
		GENERAL,
		CARDIOLOGIA,
		DERMATOLOGIA,
		PEDIATRIA,
		NEUROLOGIA,
		ORTOPEDIA;
	}

	/**
	 * Devuelve la especialidad del médico.
	 * @return : Especialidad del médico.
	 */
	public Especialidad getEspecialidad() {
		return this.especialidad;
	}
	
	/**
	 * Reasigna la especialidad del médico.
	 * @param nuevaEspecialidad : Nueva especialidad asignada.
	 */
	public void setEspecialidad(Especialidad nuevaEspecialidad) {
		this.especialidad = nuevaEspecialidad;
	}
	
    /**
     * Override de `toString` que devuelve una representación
     * en texto del médico.
     */
	@Override
	public String toString() {
		return
			"Medico -> Especialista en " + this.especialidad.toString()
			+ ". Dr. " + this.getNombre()
			+ ". con DNI " + this.getDni()
			+ " cuyo correo es " + this.getEmail()
			+ " y vive en " + this.getDireccion();
	}
}