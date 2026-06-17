package cl.socio.controller;

import cl.socio.dto.request.SocioRequestDTO;
import cl.socio.dto.response.SocioResponseDTO;
import cl.socio.service.SocioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/socio")
@RequiredArgsConstructor
@Tag(name = "Socios", description = "Operaciones relacionadas con las socios")
public class SocioController {

    @Autowired
    private final SocioService socioService;

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por id", description = "Obtiene socios por Id.")
    public ResponseEntity<?> buscar(@PathVariable Long id){
        return ResponseEntity.ok(socioService.buscarPorId(id));
    }

    @GetMapping
    @Operation(summary = "Buscar todos los socios", description = "Obtiene una lista de todos los socios.")
    public ResponseEntity<?> buscarTodo(){
        return ResponseEntity.ok(socioService.buscarTodo());
    }

    @PostMapping
    @Operation(summary = "Agregar socio", description = "Obtiene agregar socios.")
    public ResponseEntity<?> agregar(@Valid @RequestBody SocioRequestDTO dto) {
        return ResponseEntity.status(201).body(socioService.guardar(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar socio", description = "Obtiene eliminar socio mediante su Id.")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        if (socioService.buscarPorId(id).isEmpty()){
            return ResponseEntity.notFound().build();
        }
        socioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar socio", description = "Obtiene actualizar socio por su Id.")
    public ResponseEntity<SocioResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody SocioRequestDTO dto) {
        return socioService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("buscar/{nombres}")
    @Operation(summary = "Buscar por nombre", description = "Obtiene buscar socio por su nombre.")
    public ResponseEntity<?> buscarPorSocio(@PathVariable String nombres){
        return ResponseEntity.ok(socioService.buscarPorNombres(nombres));
    }

}
