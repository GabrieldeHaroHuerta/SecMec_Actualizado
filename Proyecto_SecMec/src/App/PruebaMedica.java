package App;

import java.time.LocalDate;

/**
 * PruebaMedica para un cliente que conforma una
 * entrada en su HistorialMedico.
 */
public class PruebaMedica extends EntradaHistorial {
	private TipoPrueba tipoPrueba;
	private String resultado;
	
	/**
	 * Constructor público para la PruebaMedica que incluye
	 * parámetros de la EntradaHistorial.
	 * @param fecha : Fecha de la creación de la entrada en el historial.
	 * @param idMedico : ID del médico que creo la entrada en el historial.
	 * @param causa : Causa de la creación de la entrada en el historial.
	 * @param tipoPrueba : Tipo de la PruebaMedica.
	 * @param resultado : Resultado de la PruebaMedica.
	 */
	public PruebaMedica(LocalDate fecha, String idMedico, String causa, int coste, Gravedad gravedad,
			TipoPrueba tipoPrueba, String resultado)
	{
		super(fecha, idMedico, causa, coste, gravedad);
		this.tipoPrueba = tipoPrueba;
		this.resultado = resultado;
	}
	
	/**
	 * Enum con los tipos de pruebas que se pueden realizar.
	 */
	public enum TipoPrueba {
	    ANALITICA,
	    RADIOGRAFIA,
	    RESONANCIA_MAGNETICA,
	    ECOGRAFIA,
	    ELECTROCARDIOGRAMA;
	}

	
	/**
	 * Devuelve el tipo de prueba realizada.
	 * @return : Tipo de la prueba realizada.
	 */
	public TipoPrueba getTipoPrueba() {
		return this.tipoPrueba;
	}
	
	/**
	 * Devuelve el resultado de la prueba médica.
	 * @return : Resultado de la prueba médica.
	 */
	public String getResultado() {
		return this.resultado;
	}
	
    /**
     * Devuelve el tipo de entrada en el historial.
     */
	@Override
	public String getTipo() {
		return "PRUEBA MÉDICA";
	}
	
    /**
     * Override de `toString` que devuelve una representación
     * en texto del usuario.
     */
	@Override
	public String toString() {
		return
				"Prueba de tipo " + this.tipoPrueba.toString()
				+ " para el día " + this.getFecha().toString()
				+ " por " + this.getCausa() 
				+ " con un valor de " + this.getCoste()
				+ " es un problema de gravedad " + this.getGravedad();
	}
}