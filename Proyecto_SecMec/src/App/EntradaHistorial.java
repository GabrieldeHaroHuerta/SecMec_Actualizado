package App;

import java.time.LocalDate;


/**
 * Clase abstracta que representa una entrada en el historial médico,
 * incluyendo fecha, id del médico responsable y la causa para la entrada
 * en el historial.
 */
public abstract class EntradaHistorial {
	private LocalDate fecha;
	private String idMedico;
	private String causa;
	private int coste;
	private Gravedad gravedad;
	
	/**
	 * Constructor público para la entrada en el historial.
	 * @param fecha : La fecha en la que se creó la entrada.
	 * @param idMedico : Id del médico responsable de la entrada.
	 * @param causa : Causa para la creación de la entrada.
	 */
	public EntradaHistorial(LocalDate fecha, String idMedico, String causa, int coste, Gravedad gravedad) {
		this.fecha = fecha;
		this.idMedico = idMedico;
		this.causa = causa;
		this.coste = coste;
		this.gravedad = gravedad;
	}
	
	public enum Gravedad {
		LEVE,
		MODERADA,
		GRAVE,
		MUY_GRAVE;
	}
	
	/**
	 * Devuelve la fecha de la creación de la entrada.
	 * @return : Fecha de la creación de la entrada.
	 */
	public LocalDate getFecha() {
		return this.fecha;
	}
	
	/**
	 * Devuelve el ID del médico responsable de la creación de la entrada.
	 * @return : ID del médico responsable de la creación de la entrada.
	 */
	public String getIdMedico() {
		return this.idMedico;
	}
	
	/**
	 * Devuelve la causa de la creación de la entrada.
	 * @return : Causa de la creación de la entrada.
	 */
	public String getCausa() {
		return this.causa;
	}
	
	public Gravedad getGravedad() {
		return this.gravedad;
	}
	
	public int getCoste() {
		return this.coste;
	}
	
	/**
	 * Función abstracta que devuelve el tipo de la entrada.
	 * @return : Tipo  de la entrada en el historial.
	 */
	public abstract String getTipo();
}