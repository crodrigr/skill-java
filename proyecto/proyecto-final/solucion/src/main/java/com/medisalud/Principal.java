package com.medisalud;

import com.medisalud.controlador.ControladorMediSalud;
import com.medisalud.notificacion.HiloNotificaciones;
import com.medisalud.notificacion.ObservadorCitaNotificacion;
import com.medisalud.persistencia.jdbc.CitaDAO;
import com.medisalud.persistencia.jdbc.ConsultaDAO;
import com.medisalud.persistencia.jdbc.FacturaDAO;
import com.medisalud.persistencia.jdbc.MedicoDAO;
import com.medisalud.persistencia.jdbc.PacienteDAO;
import com.medisalud.repository.GestorClinica;
import com.medisalud.service.FachadaAgendamiento;
import com.medisalud.service.ServicioCitas;
import com.medisalud.service.ServicioFacturacion;
import com.medisalud.service.ServicioMedicos;
import com.medisalud.service.ServicioPacientes;
import com.medisalud.vista.VistaConsola;

public class Principal {

    public static void main(String[] args) throws InterruptedException {
        ConsultaDAO consultaDAO = new ConsultaDAO();
        PacienteDAO pacienteDAO = new PacienteDAO(consultaDAO);
        MedicoDAO medicoDAO = new MedicoDAO();
        CitaDAO citaDAO = new CitaDAO(pacienteDAO, medicoDAO);
        FacturaDAO facturaDAO = new FacturaDAO(citaDAO);
        GestorClinica.inicializar(pacienteDAO, medicoDAO, citaDAO);

        HiloNotificaciones hiloNotificaciones = new HiloNotificaciones();
        hiloNotificaciones.start();
        ObservadorCitaNotificacion observador = new ObservadorCitaNotificacion(hiloNotificaciones);

        ServicioPacientes servicioPacientes = new ServicioPacientes(pacienteDAO);
        ServicioMedicos servicioMedicos = new ServicioMedicos(medicoDAO);
        ServicioCitas servicioCitas = new ServicioCitas(citaDAO, consultaDAO, observador);
        ServicioFacturacion servicioFacturacion = new ServicioFacturacion(facturaDAO);

        FachadaAgendamiento fachadaAgendamiento = new FachadaAgendamiento(
                servicioPacientes, servicioMedicos, servicioCitas, observador);

        ControladorMediSalud controlador = new ControladorMediSalud(
                servicioPacientes, servicioMedicos, servicioCitas, servicioFacturacion, fachadaAgendamiento);

        VistaConsola vista = new VistaConsola(controlador);
        vista.mostrarMenu();

        hiloNotificaciones.detener();
        hiloNotificaciones.join();
    }
}
