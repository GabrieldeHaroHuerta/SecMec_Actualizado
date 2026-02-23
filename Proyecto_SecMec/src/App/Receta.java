package App;

import java.time.LocalDate;
import java.util.List;

/**
 * Receta para el paciente que conforma una entrada en
 * su historial médico.
 */
public class Receta extends EntradaHistorial {
	private List<String> medicamentos;
	
	/**
	 * Constructor público de la receta que incluye
	 * parámetros de la EntradaHistorial.
	 * @param fecha : Fecha de la entrada en el historial.
	 * @param idMedico : ID del médico que creó la entrada en el historial.
	 * @param medicamentos : Medicamentos incluidos en la receta.
	 */
	public Receta(LocalDate fecha, String idMedico, List<String> medicamentos, int coste, Gravedad gravedad) {
		super(fecha, idMedico, null, coste, gravedad);
		this.medicamentos = medicamentos;
	}
	
	/**
	 * Devuelve los medicamentos de la receta.
	 * @return : Medicamentos de la receta.
	 */
	public String getMedicamentos() {
		return this.medicamentos.toString();
	}
	
	/**
	 * Devuelve el tipo de la entrada en el historial.
	 */
	public String getTipo() {
		return "RECETA";
	}
	
    /**
     * Override de `toString` que devuelve una representación
     * en texto de la receta médica.
     */
	@Override
	public String toString() {
		return
				"Receta a fecha de " + this.getFecha().toString() 
				+ ", Precio: " + this.getCoste()
				+ ", Tiene una gravedad: " + this.getGravedad()
				+ ". Medicamentos: " + this.medicamentos.toString();
	}
}