package cl.socio.SocioTestMock;

import cl.socio.dto.request.SocioRequestDTO;
import cl.socio.dto.response.SocioResponseDTO;
import cl.socio.model.Socio;
import cl.socio.repository.SocioRepository;
import cl.socio.service.SocioService;
import cl.socio.webclient.NotificacionClient;
import cl.socio.webclient.PlanSuscripcionClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

public class SocioServiceTest {

    @Mock
    private SocioRepository socioRepository;

    @Mock
    private PlanSuscripcionClient planSuscripcionClient;

    @Mock
    private NotificacionClient notificacionClient;

    @InjectMocks
    private SocioService socioService;

    @Test
    void deberiaGuardarSocio() {
        SocioRequestDTO dto = SocioServiceMock.crearSocioRequest(
                "Juan", "Pérez", "12345678-9", 987654321,
                LocalDate.of(1990, 5, 20), 1L, 1L);

        Map<String, Object> plan = Map.of("nombre", "Plan Básico");
        Map<String, Object> notificacion = Map.of("mensaje", "Bienvenido al gimnasio");

        when(planSuscripcionClient.obtenerPlanSuscripcionId(1L)).thenReturn(plan);
        when(notificacionClient.obtenerNotificaiconId(1L)).thenReturn(notificacion);

        Socio socioGuardado = SocioServiceMock.crearSocio(1L, dto.getNombres(), dto.getApellidos(), dto.getRun(),
                dto.getTelefono(), dto.getFechaNacimiento(), dto.getPlanSuscripcionId(), dto.getNotificacionId());

        when(socioRepository.save(any(Socio.class))).thenReturn(socioGuardado);

        SocioResponseDTO resultado = socioService.guardar(dto);

        assertEquals("Juan", resultado.getNombres());
        assertEquals("Plan Básico", resultado.getPlanSuscripcion());
        assertEquals("Bienvenido al gimnasio", resultado.getNotificacion());
        verify(socioRepository).save(any(Socio.class));
    }

    @Test
    void deberiaActualizarSocio() {
        Socio existente = SocioServiceMock.crearSocio(1L, "Pedro", "López", "98765432-1",
                123456789, LocalDate.of(1985, 3, 15), 1L, 1L);

        SocioRequestDTO dto = SocioServiceMock.crearSocioRequest(
                "Ana", "Gómez", "11111111-1", 555555555,
                LocalDate.of(1995, 8, 10), 2L, 2L);

        Map<String, Object> plan = Map.of("nombre", "Plan Premium");
        Map<String, Object> notificacion = Map.of("mensaje", "Recordatorio de pago");

        when(socioRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(planSuscripcionClient.obtenerPlanSuscripcionId(2L)).thenReturn(plan);
        when(notificacionClient.obtenerNotificaiconId(2L)).thenReturn(notificacion);
        when(socioRepository.save(any(Socio.class))).thenReturn(existente);

        Optional<SocioResponseDTO> resultado = socioService.actualizar(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals("Ana", resultado.get().getNombres());
        assertEquals("Plan Premium", resultado.get().getPlanSuscripcion());
        assertEquals("Recordatorio de pago", resultado.get().getNotificacion());
        verify(socioRepository).findById(1L);
        verify(socioRepository).save(any(Socio.class));
    }

    @Test
    void deberiaEliminarSocio() {
        socioService.eliminar(1L);
        verify(socioRepository).deleteById(1L);
    }

    @Test
    void deberiaBuscarTodosLosSocios() {
        Socio s1 = SocioServiceMock.crearSocio(1L, "Juan", "Pérez", "12345678-9", 987654321,
                LocalDate.of(1990, 5, 20), 1L, 1L);
        Socio s2 = SocioServiceMock.crearSocio(2L, "Ana", "Gómez", "11111111-1", 555555555,
                LocalDate.of(1995, 8, 10), 2L, 2L);

        Map<String, Object> plan = Map.of("nombre", "Plan Básico");
        Map<String, Object> notificacion = Map.of("mensaje", "Bienvenido al gimnasio");

        when(socioRepository.findAll()).thenReturn(List.of(s1, s2));
        when(planSuscripcionClient.obtenerPlanSuscripcionId(any(Long.class))).thenReturn(plan);
        when(notificacionClient.obtenerNotificaiconId(any(Long.class))).thenReturn(notificacion);

        List<SocioResponseDTO> resultado = socioService.buscarTodo();

        assertEquals(2, resultado.size());
        assertEquals("Juan", resultado.get(0).getNombres());
        verify(socioRepository).findAll();
    }

    @Test
    void deberiaBuscarSocioPorId() {
        Socio socio = SocioServiceMock.crearSocio(1L, "Carlos", "Ramírez", "22222222-2", 999999999,
                LocalDate.of(1980, 1, 1), 1L, 1L);

        Map<String, Object> plan = Map.of("nombre", "Plan VIP");
        Map<String, Object> notificacion = Map.of("mensaje", "Recuerda tu clase de mañana");

        when(socioRepository.findById(1L)).thenReturn(Optional.of(socio));
        when(planSuscripcionClient.obtenerPlanSuscripcionId(1L)).thenReturn(plan);
        when(notificacionClient.obtenerNotificaiconId(1L)).thenReturn(notificacion);

        Optional<SocioResponseDTO> resultado = socioService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Carlos", resultado.get().getNombres());
        assertEquals("Plan VIP", resultado.get().getPlanSuscripcion());
        assertEquals("Recuerda tu clase de mañana", resultado.get().getNotificacion());
        verify(socioRepository).findById(1L);
    }

}
