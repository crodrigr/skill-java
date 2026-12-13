package com.medisalud.notificacion;

import com.medisalud.entity.Cita;
import com.medisalud.util.ContadorCodigos;

public class ObservadorCitaNotificacion implements ObservadorCita {

    private final HiloNotificaciones hiloNotificaciones;
    private final ContadorCodigos contadorAvisos = new ContadorCodigos("N");

    public ObservadorCitaNotificacion(HiloNotificaciones hiloNotificaciones) {
        this.hiloNotificaciones = hiloNotificaciones;
    }

    @Override
    public void notificarCambioEstado(Cita cita) {
        hiloNotificaciones.encolar("La cita " + cita.getCodigo() + " ahora esta " + cita.getEstado()
                + " (aviso " + contadorAvisos.siguienteCodigo() + ")");
    }
}
