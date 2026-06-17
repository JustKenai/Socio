package cl.socio.service;

import cl.socio.dto.request.SocioRequestDTO;
import cl.socio.dto.response.SocioResponseDTO;
import cl.socio.model.Socio;
import cl.socio.repository.SocioRepository;
import cl.socio.webclient.NotificacionClient;
import cl.socio.webclient.PlanSuscripcionClient;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SocioService {

    private final SocioRepository socioRepository;
    private final PlanSuscripcionClient planSuscripcionClient;
    private final NotificacionClient notificacionClient;



    private SocioResponseDTO mapToDTO(Socio socio){
        Map<String, Object> planSuscripcion = planSuscripcionClient.obtenerPlanSuscripcionId(socio.getPlanSuscripcionId());
        Map<String, Object> notificacion = notificacionClient.obtenerNotificaiconId(socio.getNotificacionId());

        String planNombre = (String) planSuscripcion.get("nombre");
        String notificacionDescripcion = (String) notificacion.get("mensaje");


        return new SocioResponseDTO(
                socio.getId(),
                socio.getNombres(),
                socio.getApellidos(),
                socio.getRun(),
                socio.getTelefono(),
                socio.getFechaNacimiento(),
                planNombre,
                notificacionDescripcion
        );

    }

    public void eliminar(Long id){
        socioRepository.deleteById(id);
    }


    public List<SocioResponseDTO> buscarTodo(){
        return socioRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public Optional<SocioResponseDTO> buscarPorId(Long id){
        return socioRepository.findById(id).map(this::mapToDTO);
    }

    public SocioResponseDTO guardar(SocioRequestDTO dto){
        Map<String, Object> planSuscripcion = planSuscripcionClient.obtenerPlanSuscripcionId(dto.getPlanSuscripcionId());
        Map<String, Object> notificacion = notificacionClient.obtenerNotificaiconId(dto.getNotificacionId());

        if (planSuscripcion.isEmpty()){
            throw new RuntimeException("Entrenador no encontrado");
        }

        if (notificacion.isEmpty()){
            throw new RuntimeException("Horario no encontrado");
        }

        Socio clase = new Socio(
                null,
                dto.getNombres(),
                dto.getApellidos(),
                dto.getRun(),
                dto.getTelefono(),
                dto.getFechaNacimiento(),
                dto.getPlanSuscripcionId(),
                dto.getNotificacionId()
        );
        return mapToDTO(socioRepository.save(clase));
    }

    public Optional<SocioResponseDTO> actualizar(Long id, SocioRequestDTO dto) {
        return socioRepository.findById(id).map(existente -> {
            Map<String, Object> planSuscripcion = planSuscripcionClient.obtenerPlanSuscripcionId(dto.getPlanSuscripcionId());
            Map<String, Object> notificacion = notificacionClient.obtenerNotificaiconId(dto.getNotificacionId());


            if (planSuscripcion.isEmpty()){
                throw new RuntimeException("Entrenador no encontrado");
            }
            if (notificacion.isEmpty()){
                throw new RuntimeException("Horario no encontrado");
            }
            existente.setNombres(dto.getNombres());
            existente.setApellidos(dto.getApellidos());
            existente.setRun(dto.getRun());
            existente.setTelefono(dto.getTelefono());
            existente.setFechaNacimiento(dto.getFechaNacimiento());
            existente.setPlanSuscripcionId(dto.getPlanSuscripcionId());
            existente.setNotificacionId(dto.getNotificacionId());
            return mapToDTO(socioRepository.save(existente));
        });
    }
    public List<SocioResponseDTO> buscarPorNombres(String nombres) {
        return socioRepository.findByNombres(nombres)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

}
