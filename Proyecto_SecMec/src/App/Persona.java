package App;

/**
 * Clase abstracta que representa la base de una Persona.
 */
public abstract class Persona {
	private String nombre;
	private String dni;
	private String email;
	private String direccion;
	
	/**
	 * Constructor público para las clases que extiendan Persona.
	 * @param nombre : Nombre de la persona.
	 * @param dni : DNI de la persona.
	 * @param email : Email de la persona.
	 * @param direccion : Dirección de la persona.
	 */
	public Persona (String nombre, String dni, String email, String direccion) {
		this.nombre = nombre;
		this.dni = dni;
		this.email = email;
		this.direccion = direccion;
	}
	
	/**
	 * Devuelve el nombre de la persona.
	 * @return : Nombre de la persona.
	 */
	public String getNombre() {
		return this.nombre;
	}
	
	/**
	 * Reasigna el nombre de la persona.
	 * @param nuevoNombre : Nuevo nuevo nombre de la persona.
	 */
	public void setNombre (String nuevoNombre) {
		this.nombre = nuevoNombre;
	}
	
	/**
	 * Devuelve el DNI de la persona.
	 * @return : DNI de la persona.
	 */
	public String getDni() {
		return this.dni;
	}
	
	/**
	 * Reasigna el DNI de la persona.
	 * @param nuevoDni : Nuevo DNI que asignar a la persona.
	 */
	public void setDni (String nuevoDni) {
		this.dni = nuevoDni;
	}
	
	/**
	 * Devuelve el Email de la persona.
	 * @return : Email de la persona.
	 */
	public String getEmail() {
		return this.email;
	}
	
	/**
	 * Reasigna el Email de la persona.
	 * @param nuevoEmail : Nuevo Email de la persona.
	 */
	void setEmail (String nuevoEmail) {
		this.email = nuevoEmail;
	}
	
	/**
	 * Devuelve la dirección de la persona.
	 * @return : Dirección de la persona.
	 */
	public String getDireccion() {
		return this.direccion;
	}
	
	/**
	 * Reasigna la dirección de la persona.
	 * @param nuevaDireccion : Nueva dirección de la persona.
	 */
	public void setDireccion(String nuevaDireccion) {
		this.direccion = nuevaDireccion;
	}
	
	/**
	 * Override a `toString` que devuelve una representación
	 * en texto de la clase.
	 */
	@Override
	public String toString() {
		return "Persona( nombre: \"" + this.nombre
				+ "\", dni: \"" + this.dni
				+ "\", email: \"" + this.email
				+ "\", direccion: \"" + this.direccion
				+ "\" )";
	}
}