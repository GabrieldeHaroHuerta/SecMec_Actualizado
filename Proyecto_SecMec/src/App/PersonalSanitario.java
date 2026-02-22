package App;

/**
 * Clase del personal sanitario que extiende de la clase Usuario.
 */
public abstract class PersonalSanitario extends Usuario {
	private String numeroColegiado;
	
	/**
	 * Constructor público para el PersonalSanitario incluyendo
	 * los parámetros del usuario.
	 * @param nombre : Nombre del usuario.
	 * @param dni : DNI del usuario.
	 * @param email : Email del usuario.
	 * @param direccion : Dirección del usuario.
	 * @param username : Apodo del usuario.
	 * @param passwordHash : Hash de la contraseña del usuario.
	 * @param salt : Salt de la contraseña del usuario.
	 * @param numeroColegiado : Número de colegiado del personal sanitario.
	 */
	public PersonalSanitario(String nombre, String dni, String email, String direccion,
			String username, String passwordHash, String salt, String numeroColegiado)
	{
		super(nombre, dni, email, direccion, username, passwordHash, salt);
		this.numeroColegiado = numeroColegiado;
	}
	
	/**
	 * Devuelve el número de colegiado del personal sanitario.
	 * @return : Número de colegiado del personal sanitario.
	 */
	public String getNumeroColegiado() {
		return this.numeroColegiado;
	}
	
	/**
	 * Establece de nuevo el número de colegiado del personal sanitario.
	 * @param nuevoNumeroColegiado : Nuevo número del personal sanitario.
	 */
	public void setNumeroColegiado(String nuevoNumeroColegiado) {
		this.numeroColegiado = nuevoNumeroColegiado;
	}
}