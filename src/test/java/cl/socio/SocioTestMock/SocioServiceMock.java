package cl.socio.SocioTestMock;

import cl.socio.dto.request.SocioRequestDTO;
import cl.socio.dto.response.SocioResponseDTO;
import cl.socio.model.Socio;

import java.time.LocalDate;

public class SocioServiceMock {

    public static Socio crearSocio(Long id, String nombres, String apellidos, String run,
                                   Integer telefono, LocalDate fechaNacimiento,
                                   Long planSuscripcionId, Long notificacionId) {
        return new Socio(id, nombres, apellidos, run, telefono, fechaNacimiento, planSuscripcionId, notificacionId);
    }

    public static SocioRequestDTO crearSocioRequest(String nombres, String apellidos, String run,
                                                    Integer telefono, LocalDate fechaNacimiento,
                                                    Long planSuscripcionId, Long notificacionId) {
        return new SocioRequestDTO(nombres, apellidos, run, telefono, fechaNacimiento, planSuscripcionId, notificacionId);
    }

    public static SocioResponseDTO crearSocioResponse(Long id, String nombres, String apellidos, String run,
                                                      Integer telefono, LocalDate fechaNacimiento,
                                                      String planSuscripcion, String notificacion) {
        return new SocioResponseDTO(id, nombres, apellidos, run, telefono, fechaNacimiento, planSuscripcion, notificacion);
    }
}
