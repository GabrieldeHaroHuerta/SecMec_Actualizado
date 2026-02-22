package App;

/**
 * Clase que representa personal administrativo extendiendo
 * de la clase Usuario.
 */
public class Administrativo extends Usuario {
    private String idAdministrativo;

    /**
     * Constructor público del personal administrativo que
     * incluye parámetros del Usuario y Persona,
     * @param nombre : Nombre de la persona.
     * @param dni : DNI de la persona.
     * @param email: Email de la persona.
     * @param direccion : Dirección de la persona.
     * @param username : Apodo del usuario. 
     * @param passwordHash : Hash de la contraseña del usuario.
     * @param salt : Salt de la contraseña del usuario.
     * @param idAdministrativo : ID Administrativo del administrador.
     */
    public Administrativo(String nombre, String dni, String email, String direccion,
                          String username, String passwordHash, String salt, String idAdministrativo)
    {
        super(nombre, dni, email, direccion, username, passwordHash, salt);
        this.idAdministrativo = idAdministrativo;
    }

    /**
     * Devuelve el ID administrativo del administrador.
     * @return : ID administrativo del administrador.
     */
    public String getIdAdministrativo() {
        return idAdministrativo;
    }

    /**
     * Reasigna el ID administrativo del administrador.
     * @param nuevoIdAdministrativo : Nuevo ID administrativo.
     */
    public void setIdAdministrativo(String nuevoIdAdministrativo) {
        this.idAdministrativo = nuevoIdAdministrativo;
    }

    /**
     * Asigna un médico a un paciente.
     * @param paciente : Paciente al que asignar el médico.
     * @param medico : Médico que será asignado al paciente.
     */
    public void asignarMedico(Paciente paciente, Medico medico) {
        paciente.setMedicoAsignado(medico);
    }

    /**
     * Añade una entrada de tipo PruebaMedica al historial del paciente.
     * @param paciente : Paciente al que asignar la prueba.
     * @param prueba : Prueba que será asignada.
     */
    public void asignarPrueba(Paciente paciente, PruebaMedica prueba) {
        paciente.getHistorial().agregarEntrada(prueba);
    }

    /**
     * Override de `toString` que devuelve una representación
     * en texto del administrador.
     */
    @Override
    public String toString() {
    	return
			"Administrativo (" + this.idAdministrativo
			+ ") -> Admin " + this.getNombre()
			+ " con DNI " + this.getDni()
			+ ", cuyo correo es " + this.getEmail()
			+ " y vive en " + this.getDireccion();
    }
}