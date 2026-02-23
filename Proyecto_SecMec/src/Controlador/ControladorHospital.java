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
    	Medico medico1 = new Medico("Dr. Ventura", "1234567V", "ventura@secmed.com",
    						"Calle BuenaVista 123", "ventura", "hash123", "salt123", "MED-001",
    						Medico.Especialidad.GENERAL);
    	Administrativo admin1 = new Administrativo("Admin Pepe", "7654321A", "pepe@secmed.com",
    						"Oficina 1", "pepe", "hash789", "salt789", "ADM-001");
    	
    	vista.mostrarMensaje("\n --- Usuarios Creados ---");
    	vista.mostrarUsuario(medico1);
    	vista.mostrarUsuario(admin1);
    	
    	// Crear Paciente
    	Paciente paciente1 = new Paciente("Juan Perez", "12345678Z", "juan@gmail.com", "Calle del Rey 33", medico1);
    	vista.mostrarMensaje("\n--- Paciente Creado ---");
    	vista.mostrarPaciente(paciente1);
    	
    	Paciente paciente2 = new Paciente("Carla Ortega", "12345678Z", "carla@gmail.com", "Calle BuenaAventura 13", medico1);
    	vista.mostrarMensaje("\n--- Paciente Creado ---");
    	vista.mostrarPaciente(paciente2);
    	
    	// Actividad Médica (Historial)
    	Receta receta1 = new Receta(LocalDate.now(), medico1.getUsername(),
    	        Arrays.asList("Paracetamol", "Agua"), 25, EntradaHistorial.Gravedad.LEVE);
    	
    	Receta receta2 = new Receta(LocalDate.now(), medico1.getUsername(),
    	        Arrays.asList("Ibuprofeno", "Agua"), 15, EntradaHistorial.Gravedad.MODERADA);
    	
    	Receta receta3 = new Receta(LocalDate.now(), medico1.getUsername(),
    	        Arrays.asList("Isia Plus", "Agua"), 40, EntradaHistorial.Gravedad.GRAVE);
    	
    	PruebaMedica prueba1 = new PruebaMedica(LocalDate.now().minusDays(2), medico1.getUsername(),
    	        "Control rutinario anual", 120, EntradaHistorial.Gravedad.MODERADA,
    	        PruebaMedica.TipoPrueba.ANALITICA, "Colesterol alto");
    	
    	PruebaMedica prueba2 = new PruebaMedica(LocalDate.now().minusDays(2), medico1.getUsername(),
    	        "Control rutinario anual", 170, EntradaHistorial.Gravedad.GRAVE,
    	        PruebaMedica.TipoPrueba.RADIOGRAFIA, "Gripe");
    	
    	PruebaMedica prueba3 = new PruebaMedica(LocalDate.now().minusDays(2), medico1.getUsername(),
    	        "Control rutinario anual", 300, EntradaHistorial.Gravedad.MUY_GRAVE,
    	        PruebaMedica.TipoPrueba.ECOGRAFIA, "Cancer de Mama");
    	
    	vista.mostrarMensaje("\n--- Actividad Médica ---");
    	vista.mostrarMensaje("Médico prescribe receta...");
    	paciente1.getHistorial().agregarEntrada(receta1);
    	paciente2.getHistorial().agregarEntrada(receta2);
    	paciente2.getHistorial().agregarEntrada(receta3);
    	
    	vista.mostrarMensaje("Administrativo asigna prueba médica...");
    	admin1.asignarPrueba(paciente1, prueba1);
    	admin1.asignarPrueba(paciente1, prueba2);
    	admin1.asignarPrueba(paciente2, prueba3);
    	
    	vista.mostrarHistorial(paciente1.getHistorial());
    	vista.mostrarHistorial(paciente2.getHistorial());
    }
}
