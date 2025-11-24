package com.duocuc.adoptapet.controller;

import com.duocuc.adoptapet.dto.MascotaDTO;
import com.duocuc.adoptapet.model.Mascota;
import com.duocuc.adoptapet.service.MascotaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestionar las operaciones de Mascota.
 * Endpoints disponibles en /api/mascotas
 */
@RestController
@RequestMapping("/api/mascotas")
@CrossOrigin(origins = "*")
public class MascotaController {

    @Autowired
    private MascotaService mascotaService;

    /**
     * GET /api/mascotas
     * Obtiene todas las mascotas.
     */
    @GetMapping
    public ResponseEntity<List<Mascota>> obtenerTodas() {
        List<Mascota> mascotas = mascotaService.obtenerTodas();
        return ResponseEntity.ok(mascotas);
    }

    /**
     * GET /api/mascotas/{id}
     * Obtiene una mascota por ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Mascota> obtenerPorId(@PathVariable Long id) {
        return mascotaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/mascotas/favoritos
     * Obtiene todas las mascotas favoritas.
     */
    @GetMapping("/favoritos")
    public ResponseEntity<List<Mascota>> obtenerFavoritas() {
        List<Mascota> favoritas = mascotaService.obtenerFavoritas();
        return ResponseEntity.ok(favoritas);
    }

    /**
     * GET /api/mascotas/especie/{especie}
     * Obtiene mascotas por especie.
     */
    @GetMapping("/especie/{especie}")
    public ResponseEntity<List<Mascota>> obtenerPorEspecie(@PathVariable String especie) {
        List<Mascota> mascotas = mascotaService.obtenerPorEspecie(especie);
        return ResponseEntity.ok(mascotas);
    }

    /**
     * GET /api/mascotas/buscar?nombre={nombre}
     * Busca mascotas por nombre.
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<Mascota>> buscarPorNombre(@RequestParam String nombre) {
        List<Mascota> mascotas = mascotaService.buscarPorNombre(nombre);
        return ResponseEntity.ok(mascotas);
    }

    /**
     * POST /api/mascotas
     * Crea una nueva mascota.
     */
    @PostMapping
    public ResponseEntity<Mascota> crear(@Valid @RequestBody MascotaDTO mascotaDTO) {
        Mascota nuevaMascota = mascotaService.crear(mascotaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaMascota);
    }

    /**
     * PUT /api/mascotas/{id}
     * Actualiza una mascota existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Mascota> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody MascotaDTO mascotaDTO) {
        return mascotaService.actualizar(id, mascotaDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * PUT /api/mascotas/{id}/favorito
     * Alterna el estado de favorito de una mascota.
     */
    @PutMapping("/{id}/favorito")
    public ResponseEntity<Mascota> toggleFavorito(@PathVariable Long id) {
        return mascotaService.toggleFavorito(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE /api/mascotas/{id}
     * Elimina una mascota.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = mascotaService.eliminar(id);
        return eliminado ? 
                ResponseEntity.noContent().build() : 
                ResponseEntity.notFound().build();
    }
}
