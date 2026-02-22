package App;

/**
 * Clase que define un Usuario en el hospital extendiendo la clase Persona.
 */
public class Usuario extends Persona {
    private String username;
    private String passwordHash;
    private String salt;

    /**
     * Constructor público del usuario que utiliza algunos parámetros
     * de la clase Persona.
     * @param nombre : Nombre de la persona.
     * @param dni : DNI de la persona.
     * @param email : Email de la persona.
     * @param direccion : Dirección de la persona.
     * @param username : Apodo del usuario.
     * @param passwordHash : Hash de la contraseña del usuario.
     * @param salt : Salt de la contraseña del usuario.
     */
    public Usuario(String nombre, String dni, String email,String direccion,
    		String username, String passwordHash, String salt)
    {
        super(nombre, dni, email, direccion);
        this.username = username;
        this.passwordHash = passwordHash;
        this.salt = salt;
    }

    /**
     * Devuelve el apodo del usuario.
     * @return : Apodo del usuario.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Devuelve el hash de la contraseña del usuario.
     * @return : Hash de la contraseña del usuario.
     */
    public String getPasswordHash() {
        return passwordHash;
    }

    /**
     * Devuelve el salt de la contraseña del usuario.
     * @return : Salta de la contraseña del usuario.
     */
    public String getSalt() {
        return salt;
    }

    /**
     * Reasigna el apodo del usuario.
     * @param nuevoUsername : Nuevo apodo el usuario.
     */
    public void setUsername(String nuevoUsername) {
        this.username = nuevoUsername;
    }

    /**
     * Reasigna el hash de la contraseña del usuario.
     * @param nuevoPasswordHash : Nuevo hash de la contraseña.
     */
    public void setPasswordHash(String nuevoPasswordHash) {
        this.passwordHash = nuevoPasswordHash;
    }

    /**
     * Reasigna el salt de la contraseña.
     * @param nuevoSalt : Nuevo salt de la contraseña.
     */
    public void setSalt(String nuevoSalt) {
        this.salt = nuevoSalt;
    }

    /**
     * Override de `toString` que devuelve una representación
     * en texto del usuario.
     */
    @Override
    public String toString() {
        return "Usuario(" +
               "username='" + username + '\'' +
               ", passwordHash='" + passwordHash + '\'' +
               ", salt='" + salt + '\'' +
               ")\n" + super.toString();
    }
}
