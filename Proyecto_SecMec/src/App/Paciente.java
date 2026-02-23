package App;

/**
 * Clase de Paciente del hospital que extiende de la clase abstracta Persona.
 */
public class Paciente extends Persona {
    private HistorialMedico historial;
    private Medico medicoAsignado;

    /**
     * Constructor público de la clase Paciente que usa los parámetros de
     * la clase Persona.
     * @param nombre : Nombre de la persona.
     * @param dni : DNI de la persona.
     * @param email : Email de la persona.
     * @param direccion : Dirección de la persona.
     */
    public Paciente(String nombre, String dni, String email, String direccion, Medico medicoAsignado) {
        super(nombre, dni, email, direccion);
        // Establece los valores por defecto del historial médico
        // y el médico como vacíos.
        this.historial = new HistorialMedico();
        this.medicoAsignado = medicoAsignado;
    }

    /**
     * Devuelve el historial el médico del paciente.
     * @return : El HistorialMedico del paciente.
     */
    public HistorialMedico getHistorial() {
        return this.historial;
    }

    /**
     * Devuelve el médico que está asignado a este paciente.
     * @return : el Medico asignado a este paciente.
     */
    public Medico getMedicoAsignado() {
        return this.medicoAsignado;
    }

    /**
     * Devuelve el HistorialMedico de este paciente.
     * @param historial : HistorialMedico del paciente.
     */
    public void setHistorial(HistorialMedico historial) {
        this.historial = historial;
    }

    /**
     * Reasigna el médico asignado a este paciente.
     * @param medicoAsignado : El nuevo médico que asignar a este cliente.
     */
    public void setMedicoAsignado(Medico medicoAsignado) {
        this.medicoAsignado = medicoAsignado;
    }

    /**
     * Override a `toString` que devuelve una representación en texto
     * del Paciente.
     */
    @Override
    public String toString() {
        return
        	"Datos del paciente: " + this.getNombre()
        	+ " con DNI " + this.getDni()
        	+ ", cuyo correo es " + this.getEmail()
        	+ " y vive en " + this.getDireccion()
        	+ "\n"
        	+ "Medico asignado: " + (this.medicoAsignado != null ? this.medicoAsignado.getNombre() : "N/A")
        	+ "\n"
        	+ "Historial: Entradas = " + this.historial.getEntradas().size() + "\n"
        	+ "Costes Totales: " + this.historial.obtenerTotalCostes() + "\n"
        	+ "Receta por el genero: " + this.historial.obtenerRecetasPorGravedad(EntradaHistorial.Gravedad.GRAVE);
    }
}