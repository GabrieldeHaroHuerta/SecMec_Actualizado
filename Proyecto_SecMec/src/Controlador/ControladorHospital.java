package Controlador;

import Vista.VistaHospital;

import java.time.LocalDate;
import java.util.Arrays;

import App.*;

/**
 * Controlador del programa.
 * Encargado de manejar los datos del modelo
 * e interactuar con la vista para mostrar los datos.
 */
public class ControladorHospital {
    private VistaHospital vista;
    
    /**
     * Constructor público del controlador.
     * Se crea una instancia de la vista que es asignada a este controlador.
     */
    public ControladorHospital() {
        this.vista = new VistaHospital();
    }
    /**
     * Inicia la ejecución y pruebas del modelo
     */
    public void iniciar() {
    	vista.mostrarMensaje("Pruebas -------");
    	
    	// Crear Usuarios del Sistema
    	Medico medico1 = new Medico("Dr. House", "1111111H", "house@secmed.com",
    						"Calle Falsa 123", "house", "hash123", "salt123", "MED-001",
    						Medico.Especialidad.GENERAL);
    	Administrativo admin1 = new Administrativo("Admin Pepe", "3333333A", "pepe@secmed.com",
    						"Oficina 1", "pepe", "hash789", "salt789", "ADM-001");
    	
    	vista.mostrarMensaje("\n --- Usuarios Creados ---");
    	vista.mostrarUsuario(medico1);
    	vista.mostrarUsuario(admin1);
    	
    	// Crear Paciente
    	Paciente paciente1 = new Paciente("Juan Perez", "12345678Z", "juan@gmail.com", "Calle Real 10");
    	vista.mostrarMensaje("\n--- Paciente Creado ---");
    	vista.mostrarPaciente(paciente1);
    	
    	// Actividad Médica (Historial)
    	Receta receta1 = new Receta(LocalDate.now(), medico1.getUsername(),
    						Arrays.asList("Paracetamol 1g", "Agua"));
    	PruebaMedica prueba1 = new PruebaMedica(LocalDate.now().minusDays(2), medico1.getUsername(),
    						"Control rutinario anual",
    						PruebaMedica.TipoPrueba.ANALITICA, "Colesterol alto");
    	
    	vista.mostrarMensaje("\n--- Actividad Médica ---");
    	vista.mostrarMensaje("Médico prescribe receta...");
    	paciente1.getHistorial().agregarEntrada(receta1);
    	
    	vista.mostrarMensaje("Administrativo asigna prueba médica...");
    	admin1.asignarPrueba(paciente1, prueba1);
    	
    	vista.mostrarHistorial(paciente1.getHistorial());
    }
}