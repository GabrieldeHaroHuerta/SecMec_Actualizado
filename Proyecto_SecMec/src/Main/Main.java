package Main;

import Controlador.ControladorHospital;

/**
 * Clase principal donde inicia el programa.
 * Encargada de orquestrar el resto de clases.
 */
public class Main {
	/**
	 * Función que actúa como punto de entrada.
	 * @param args : Argumenos del programa, no usado.
	 */
	public static void main(String[] args) {
		ControladorHospital hc = new ControladorHospital();
		
		hc.iniciar();
	}

}