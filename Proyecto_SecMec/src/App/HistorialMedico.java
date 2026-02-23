package App;

import java.util.ArrayList;
import java.util.List;


/**
 * Clase que representa un HistorialMedico compuesto
 * de varias entradas en el historial.
 */
public class HistorialMedico {
	private List<EntradaHistorial> entradas;
	
	/**
	 * Constructor público del historial, inicializa el
	 * historial como vacío.
	 */
	public HistorialMedico() {
		this.entradas = new ArrayList<>();
	}
	
	/**
	 * Devuelve una lista con las entradas en el historial.
	 * @return : Lista con las entradas del historial.
	 */
	public List<EntradaHistorial> getEntradas() {
		return this.entradas;
	}
	
	/**
	 * Agrega una nueva entrada en el historial médico.
	 * @param nuevaEntrada : La nueva entrada que formará parte del historial.
	 */
	public void agregarEntrada(EntradaHistorial nuevaEntrada) {
		this.entradas.add(nuevaEntrada);
	}
	
	public List<Receta> obtenerRecetasPorGravedad(EntradaHistorial.Gravedad gravedad) {
	    List<Receta> resultado = new ArrayList<>();
	    for (EntradaHistorial entrada : entradas) {
	        if (entrada.getGravedad() == gravedad) {
	            resultado.add((Receta) entrada);
	        }
	    }
	    return resultado;
	}
	
	public int obtenerTotalCostes() {
		int resultado = 0;
		for (EntradaHistorial entrada : entradas) {
			resultado = resultado + entrada.getCoste();
		}
		return resultado;
	}
	
    /**
     * Override de `toString` que devuelve una representación
     * en texto de las entradas en el historial.
     */
	@Override
	public String toString() {
		String res = "\n--- Historial del paciente ---\n";
		
		int max = this.entradas.size();
		for (int i = 0; i < max; i++) {
			res += this.entradas.get(i);
			if (i != max-1) {
				res += "\n";
			}
		}
		
		return res;
	}
}

