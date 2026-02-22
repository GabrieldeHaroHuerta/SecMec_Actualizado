package Vista;

import App.*;

/**
 * La vista del programa.
 * Encargada de mostrar de forma agradable la información
 * al usuario.
 */
public class VistaHospital {
	/**
	 * Muestra una cadena de texto por pantalla.
	 * @param mensaje : El texto a imprimir.
	 */
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    
    /**
     * Muestra la información de un usuario por pantalla.
     * @param usr : Usuario del que mostrar la información.
     */
    public void mostrarUsuario(Usuario usr) {
        System.out.println(usr.toString());
    }
    
    /**
     * Muestra la información de un paciente por pantalla.
     * Solo muestra la cantidad de entras en el historial.
     * @param paciente : Paciente del que mostrar la información.
     */
    public void mostrarPaciente(Paciente paciente) {
    	System.out.println(paciente.toString());
    }
    
    /**
     * Muestra el historial médico de un paciente por pantalla.
     * @param historial : Historial médico del paciente.
     */
    public void mostrarHistorial(HistorialMedico historial) {
    	System.out.println(historial.toString());
    }
}
